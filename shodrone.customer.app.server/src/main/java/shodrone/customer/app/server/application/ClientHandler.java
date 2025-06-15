package shodrone.customer.app.server.application;

import java.io.*;
import java.net.Socket;
import java.nio.file.Files;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ClientHandler implements Runnable {

    private final Socket socket;
    private static final Map<String, String> tokenToUser = new ConcurrentHashMap<>();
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
                handleLoginController.handleLogin(in, headers, outputStream, validTokens, tokenToUser);
                return;
            }

            // Check authentication for protected resources
            if (isProtectedPath(path)) {
                String currentUser = getCurrentUser(headers);
                if (currentUser == null) {
                    sendUnauthorized(outputStream);
                    return;
                }

                if (path.equals("/showProposals")) {
                    HandleShowShowProposalsController handleShowShowProposalsController = new HandleShowShowProposalsController();
                    handleShowShowProposalsController.showProposals(outputStream, currentUser);
                    return;
                }

                if (path.equals("/scheduledShows")) {
                    HandleShowScheduledShowsController handleShowScheduledShowsController = new HandleShowScheduledShowsController();
                    handleShowScheduledShowsController.showProposals(outputStream, currentUser);
                    return;
                }

                if (path.equals("/allShows")) {
                    HandleShowAllShowsController handleShowAllShowsController = new HandleShowAllShowsController();
                    handleShowAllShowsController.showProposals(outputStream, currentUser);
                    return;
                }

                // Handle proposal accept/reject endpoints
                if (path.matches("/showProposals/\\d+/(accept|reject)") && "POST".equalsIgnoreCase(method)) {
                    HandleAcceptDeclineProposal handleAcceptDeclineProposal = new HandleAcceptDeclineProposal();
                    handleAcceptDeclineProposal.handleProposalAction(path, outputStream);
                    return;
                }

                // Handle proposal document download endpoints
                if (path.matches("/showProposals/\\d+/download") && "GET".equalsIgnoreCase(method)) {
                    HandleDocumentDownloadController handleDocumentDownloadController = new HandleDocumentDownloadController();
                    handleDocumentDownloadController.handleDocumentDownload(path, outputStream);
                    return;
                }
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
        return
                path.equals("/showProposals") ||
                        path.equals("/scheduledShows") ||
                        path.equals("/allShows") ||
                        path.matches("/showProposals/\\d+/(accept|reject)") ||
                        path.matches("/showProposals/\\d+/download");
    }

    private boolean isAuthenticated(Map<String, String> headers) {
        String authHeader = headers.get("authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return false;
        }
        String token = authHeader.substring("Bearer ".length());
        return tokenToUser.containsKey(token);
    }


    private String getCurrentUser(Map<String, String> headers) {
        String authHeader = headers.get("authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return null;
        }
        String token = authHeader.substring("Bearer ".length());
        return tokenToUser.get(token);
    }


    public static void removeToken(String token) {
        validTokens.remove(token);
        tokenToUser.remove(token);
    }


    public static void logout(String token) {
        removeToken(token);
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
            case "js":   return "shodrone/customer/app/server/application/javascript";
            default:     return "shodrone/customer/app/server/application/octet-stream";
        }
    }
}