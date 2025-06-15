package shodrone.customer.app.server.application;

import shodrone.showProposalManagement.application.ShowProposalInfoController;

import java.io.IOException;
import java.io.OutputStream;

public class HandleAcceptDeclineProposal implements HTTPServerHandler {

    protected void handleProposalAction(String path, OutputStream outputStream) {
        try {

            ShowProposalInfoController controller = new ShowProposalInfoController();

            String[] pathParts = path.split("/");
            if (pathParts.length != 4) {
                System.out.println("[handleProposalAction] ERROR: Invalid path format - expected 4 parts, got " + pathParts.length);
                sendResponse(outputStream, "400 Bad Request", "shodrone/customer/app/server/application/json", "{\"error\":\"Invalid path format\"}");
                return;
            }

            long proposalId;

            try {
                proposalId = Long.parseLong(pathParts[2]);
            } catch (NumberFormatException e) {
                System.out.println("[handleProposalAction] ERROR: Invalid proposal ID format: " + pathParts[2]);
                sendResponse(outputStream, "400 Bad Request", "shodrone/customer/app/server/application/json", "{\"error\":\"Invalid proposal ID\"}");
                return;
            }

            String action = pathParts[3];
            if (!action.equals("accept") && !action.equals("reject")) {
                System.out.println("[handleProposalAction] ERROR: Invalid action: " + action);
                sendResponse(outputStream, "400 Bad Request", "shodrone/customer/app/server/application/json", "{\"error\":\"Invalid action. Use 'accept' or 'reject'\"}");
                return;
            }

            // Perform the action
            try {

                if ("accept".equals(action)) {
                    controller.accept(proposalId);
                } else {
                    controller.decline(proposalId);
                }

                 String successMessage = "{\"success\":true,\"message\":\"Proposal " + action + "ed successfully\",\"proposalId\":" + proposalId + "}";
                sendResponse(outputStream, "200 OK", "shodrone/customer/app/server/application/json", successMessage);
                System.out.println("[handleProposalAction] SUCCESS: Proposal " + proposalId + " " + action + "ed successfully");

            } catch (Exception e) {
                System.err.println("[handleProposalAction] ERROR performing action: " + e.getMessage());
                e.printStackTrace();
                sendResponse(outputStream, "500 Internal Server Error", "shodrone/customer/app/server/application/json",
                        "{\"error\":\"Failed to " + action + " proposal: " + escapeJsonString(e.getMessage()) + "\"}");
            }

        } catch (Exception e) {
            System.err.println("[handleProposalAction] UNEXPECTED Exception: " + e.getMessage());
            e.printStackTrace();
            try {
                sendResponse(outputStream, "500 Internal Server Error", "shodrone/customer/app/server/application/json",
                        "{\"error\":\"Internal server error: " + escapeJsonString(e.getMessage()) + "\"}");
            } catch (IOException ioException) {
                System.err.println("[handleProposalAction] Error sending error response: " + ioException.getMessage());
            }
        }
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