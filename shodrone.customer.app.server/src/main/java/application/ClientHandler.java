package application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.customerManagement.application.CustomerManagementService;
import shodrone.droneModelManagement.application.DroneModelManagementService;
import shodrone.droneModelManagement.domain.DroneModel;
import shodrone.droneModelManagement.repositories.DroneModelRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import eapli.framework.infrastructure.authz.application.Authenticator;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.showProposalManagement.application.ShowProposalManagementService;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.userManagement.domain.ShodroneRoles;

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
                HandleLoginController handleLoginController = new HandleLoginController();
                handleLoginController.handleLogin(in, headers, outputStream, validTokens);
                return;
            }

            // Check authentication for protected resources
            if (isProtectedPath(path)) {
                if (!isAuthenticated(headers)) {
                    sendUnauthorized(outputStream);
                    return;
                }
            }

            // Handle proposal accept/reject endpoints
            if (path.matches("/showProposals/\\d+/(accept|reject)") && "POST".equalsIgnoreCase(method)) {
                HandleAcceptDeclineProposal handleAcceptDeclineProposal = new HandleAcceptDeclineProposal();
                handleAcceptDeclineProposal.handleProposalAction(path, outputStream);
                return;
            }

            if (path.equals("/showProposals")) {
                HandleShowShowProposalsController handleShowShowProposalsController = new HandleShowShowProposalsController();
                handleShowShowProposalsController.showProposals(outputStream);
                return;
            }

            if (path.matches("/showProposals/\\d+/download") && "GET".equalsIgnoreCase(method)) {
                HandleDocumentDownloadController handleDocumentDownloadController = new HandleDocumentDownloadController();
                handleDocumentDownloadController.handleDocumentDownload(path, outputStream);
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


    private boolean isProtectedPath(String path) {
        // Protect API endpoints and proposal actions
        return
                path.equals("/showProposals") ||
                path.matches("/showProposals/\\d+/(accept|reject)") ||
                path.matches("/showProposals/\\d+/download");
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
}