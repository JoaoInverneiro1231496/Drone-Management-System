package application;

import eapli.framework.infrastructure.authz.application.Authenticator;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.userManagement.domain.ShodroneRoles;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class HandleLoginController implements HTTPServerHandler {

    protected void handleLogin(BufferedReader in, Map<String, String> headers, OutputStream outputStream,
                               Set<String> validTokens, Map<String, String> tokenToUser) throws IOException {
        int contentLength = Integer.parseInt(headers.getOrDefault("content-length", "0"));
        char[] body = new char[contentLength];
        in.read(body);
        String requestBody = new String(body);

        String email = extractJsonValue(requestBody, "email");
        String password = extractJsonValue(requestBody, "password");

        CustomerAppLoginController controller = new CustomerAppLoginController();
        boolean success = controller.customerLoggedIn(email, password);

        if (success) {
            String token = UUID.randomUUID().toString();

            validTokens.add(token);

            tokenToUser.put(token, email);

            sendResponse(outputStream, "200 OK", "text/plain", token);
        } else {
            sendResponse(outputStream, "401 Unauthorized", "text/plain", "Invalid credentials");
        }
    }

    protected void handleLogin(BufferedReader in, Map<String, String> headers, OutputStream outputStream, Set<String> validTokens) throws IOException {
        throw new UnsupportedOperationException("Deve usar a versão com tokenToUser map");
    }

    public void sendResponse(OutputStream outputStream, String status, String contentType, String body) throws IOException {
        sendResponse(outputStream, status, contentType, body.getBytes());
    }

    public void sendResponse(OutputStream outputStream, String status, String contentType, byte[] content) throws IOException {
        String header = "HTTP/1.1 " + status + "\r\n" +
                "Content-Type: " + contentType + "\r\n" +
                "Content-Length: " + content.length + "\r\n" +
                "Access-Control-Allow-Origin: *\r\n\r\n";
        outputStream.write(header.getBytes());
        outputStream.write(content);
        outputStream.flush();
    }

    public String escapeJsonString(String input) {
        if (input == null) return "";

        return input.replace("\\", "\\\\")    // Escape backslashes first
                .replace("\"", "\\\"")        // Escape double quotes
                .replace("\n", "\\n")         // Escape newlines
                .replace("\r", "\\r")         // Escape carriage returns
                .replace("\t", "\\t")         // Escape tabs
                .replace("\b", "\\b")         // Escape backspace
                .replace("\f", "\\f")         // Escape form feed
                .replace("/", "\\/");         // Escape forward slash (optional but safe)
    }

    public String extractJsonValue(String json, String key) {
        String pattern = "\"" + key + "\"\\s*:\\s*\"([^\"]+)\"";
        java.util.regex.Matcher matcher = java.util.regex.Pattern.compile(pattern).matcher(json);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
}