package application;

import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.customerManagement.application.CustomerManagementService;
import shodrone.droneModelManagement.application.DroneModelManagementService;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.repositories.DroneModelRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import eapli.framework.infrastructure.authz.application.Authenticator;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.Role;

import java.io.*;
import java.net.Socket;
import java.nio.file.Files;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private static final Set<String> validTokens = Collections.newSetFromMap(new ConcurrentHashMap<>());

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (InputStream inputStream = socket.getInputStream();
             OutputStream outputStream = socket.getOutputStream();
             BufferedReader in = new BufferedReader(new InputStreamReader(inputStream))) {

            String requestLine = in.readLine();
            if (requestLine == null || requestLine.isEmpty()) return;

            String[] tokens = requestLine.split(" ");
            String method = tokens[0];
            String path = tokens.length > 1 ? tokens[1] : "/";

            // Read headers
            Map<String, String> headers = new HashMap<>();
            String line;
            while ((line = in.readLine()) != null && !line.isEmpty()) {
                int idx = line.indexOf(":");
                if (idx > 0) {
                    String key = line.substring(0, idx).trim().toLowerCase();
                    String value = line.substring(idx + 1).trim();
                    headers.put(key, value);
                }
            }

            // Handle login
            if (path.equals("/login") && "POST".equalsIgnoreCase(method)) {
                handleLogin(in, headers, outputStream);
                return;
            }

            // Check authentication for protected resources
            if (isProtectedPath(path)) {
                if (!isAuthenticated(headers)) {
                    sendUnauthorized(outputStream);
                    return;
                }
            }

            // Handle endpoints
            if (path.equals("/customers")) {
                customers(outputStream);
                return;
            }

            if (path.equals("/droneModels")) {
                droneModels(outputStream);
                return;
            }

            // Serve static files
            serveStaticFile(path, headers, outputStream);

        } catch (IOException e) {
            System.err.println("Error handling client: " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException ignored) {}
        }
    }

    private void handleLogin(BufferedReader in, Map<String, String> headers, OutputStream outputStream) throws IOException {
        int contentLength = Integer.parseInt(headers.getOrDefault("content-length", "0"));
        char[] body = new char[contentLength];
        in.read(body);
        String requestBody = new String(body);

        String email = extractJsonValue(requestBody, "email");
        String password = extractJsonValue(requestBody, "password");

        Authenticator authenticator = AuthzRegistry.authenticationService();
        boolean success = authenticator.authenticate(email, password, new Role[0]).isPresent();

        if (success) {
            String token = UUID.randomUUID().toString();
            validTokens.add(token);
            sendResponse(outputStream, "200 OK", "text/plain", token);
        } else {
            sendResponse(outputStream, "401 Unauthorized", "text/plain", "Invalid credentials");
        }
    }

    private boolean isProtectedPath(String path) {
        // Remove a proteção da página HTML - a autenticação será feita via JavaScript
        return path.equals("/customers") || path.equals("/droneModels");
    }

    private boolean isAuthenticated(Map<String, String> headers) {
        String authHeader = headers.get("authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return false;
        }
        String token = authHeader.substring("Bearer ".length());
        return validTokens.contains(token);
    }

    private void serveStaticFile(String path, Map<String, String> headers, OutputStream outputStream) throws IOException {
        if (path.equals("/")) path = "/index.html";
        File file = new File("shodrone.customer.app/src/main/resources" + path);

        if (!file.exists() || !file.isFile()) {
            String notFound = "<html><body><h1>404 Not Found</h1></body></html>";
            sendResponse(outputStream, "404 Not Found", "text/html", notFound);
            return;
        }

        byte[] content = Files.readAllBytes(file.toPath());
        String contentType = getMimeType(file.getName());
        sendResponse(outputStream, "200 OK", contentType, content);
    }

    private void sendResponse(OutputStream outputStream, String status, String contentType, byte[] content) throws IOException {
        String header = "HTTP/1.1 " + status + "\r\n" +
                "Content-Type: " + contentType + "\r\n" +
                "Content-Length: " + content.length + "\r\n" +
                "Access-Control-Allow-Origin: *\r\n\r\n";
        outputStream.write(header.getBytes());
        outputStream.write(content);
        outputStream.flush();
    }

    private void sendResponse(OutputStream outputStream, String status, String contentType, String body) throws IOException {
        sendResponse(outputStream, status, contentType, body.getBytes());
    }

    private void sendUnauthorized(OutputStream outputStream) throws IOException {
        String result = "401 Unauthorized";
        String response =
                "HTTP/1.1 401 Unauthorized\r\n" +
                        "Content-Type: text/plain\r\n" +
                        "Content-Length: " + result.getBytes().length + "\r\n" +
                        "Access-Control-Allow-Origin: *\r\n\r\n";
        outputStream.write(response.getBytes());
        outputStream.write(result.getBytes());
        outputStream.flush();
    }

    private String getMimeType(String fname) {
        switch (fname.substring(fname.lastIndexOf('.') + 1)) {
            case "html": return "text/html";
            case "css":  return "text/css";
            case "js":   return "application/javascript";
            case "png":  return "image/png";
            case "jpg":
            case "jpeg": return "image/jpeg";
            case "gif":  return "image/gif";
            default:     return "application/octet-stream";
        }
    }

    private void customers(OutputStream outputStream) {
        try {
            CustomerRepository repo = PersistenceContext.repositories().customers();
            CustomerManagementService svc = new CustomerManagementService(null, repo);

            Iterable<Customer> it = svc.allCustomers();
            List<Customer> all = new ArrayList<>();
            it.forEach(all::add);

            String json = all.stream()
                    .map(c -> String.format(
                            "{\"vat\":\"%s\",\"name\":\"%s\",\"membership\":\"%s\",\"status\":\"%s\"}",
                            c.identity(), c.name(), c.membership(), c.status()))
                    .collect(Collectors.joining(",", "[", "]"));

            String header =
                    "HTTP/1.1 200 OK\r\n" +
                            "Content-Type: application/json\r\n" +
                            "Content-Length: " + json.getBytes().length + "\r\n" +
                            "Access-Control-Allow-Origin: *\r\n\r\n";

            outputStream.write(header.getBytes());
            outputStream.write(json.getBytes());
        } catch (IOException e) {
            System.err.println("Erro ao enviar customers: " + e.getMessage());
        }
    }

    private void droneModels(OutputStream outputStream) {
        try {
            DroneModelRepository repo = PersistenceContext.repositories().droneModels();
            DroneModelManagementService svc = new DroneModelManagementService(null, repo);

            Iterable<DroneModel> it = svc.allDroneModels();
            List<DroneModel> all = new ArrayList<>();
            it.forEach(all::add);

            String json = all.stream()
                    .map(d -> String.format(
                            "{\"id\":%d,\"name\":\"%s\"}",
                            d.identity(), d.getName()))
                    .collect(Collectors.joining(",", "[", "]"));

            String header =
                    "HTTP/1.1 200 OK\r\n" +
                            "Content-Type: application/json\r\n" +
                            "Content-Length: " + json.getBytes().length + "\r\n" +
                            "Access-Control-Allow-Origin: *\r\n\r\n";

            outputStream.write(header.getBytes());
            outputStream.write(json.getBytes());
        } catch (IOException e) {
            System.err.println("Erro ao enviar droneModels: " + e.getMessage());
        }
    }

    private String extractJsonValue(String json, String key) {
        String search = "\"" + key + "\"";
        int idx = json.indexOf(search);
        if (idx == -1) return null;
        int start = json.indexOf(":", idx) + 1;
        if (start == 0) return null;

        // Ignora espaços e aspas
        while (start < json.length() && (json.charAt(start) == ' ' || json.charAt(start) == '\"')) start++;
        int end = start;
        while (end < json.length() && json.charAt(end) != '\"' && json.charAt(end) != ',' && json.charAt(end) != '}') end++;
        return json.substring(start, end);
    }
}