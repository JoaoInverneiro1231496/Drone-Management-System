package application;

import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.Optional;

public class HandleDocumentDownloadController implements HTTPServerHandler {

    protected void handleDocumentDownload(String path, OutputStream outputStream) {
        try {
            System.out.println("[handleDocumentDownload] Processing path: " + path);

            // Extract proposal ID from path
            // Path format: /showProposals/{id}/download
            String[] pathParts = path.split("/");
            if (pathParts.length != 4) {
                sendResponse(outputStream, "400 Bad Request", "application/json", "{\"error\":\"Invalid path format\"}");
                return;
            }

            long proposalId;
            try {
                proposalId = Long.parseLong(pathParts[2]);
            } catch (NumberFormatException e) {
                sendResponse(outputStream, "400 Bad Request", "application/json", "{\"error\":\"Invalid proposal ID\"}");
                return;
            }

            // Get services and repositories
            ShowProposalRepository repo = PersistenceContext.repositories().showProposals();


            // Find the proposal
            Optional<ShowProposal> proposalOpt = repo.ofIdentity(proposalId);
            if (!proposalOpt.isPresent()) {
                sendResponse(outputStream, "404 Not Found", "application/json", "{\"error\":\"Proposal not found\"}");
                return;
            }

            ShowProposal proposal = proposalOpt.get();

            // Get document filename from proposal
            String documentFilename = proposal.document();

            if (documentFilename == null || documentFilename.trim().isEmpty()) {
                System.out.println("[handleDocumentDownload] No document filename available");
                sendResponse(outputStream, "404 Not Found", "application/json",
                        "{\"error\":\"No document available for this proposal\"}");
                return;
            }

            // Construct the full file path
            // Adjust this path according to your project structure
            String basePath = "shodrone.core/src/main/resources/txtFiles/showProposalFiles/";
            File documentFile = new File(basePath + documentFilename);

            // Check if file exists
            if (!documentFile.exists() || !documentFile.isFile()) {

                System.out.println("[handleDocumentDownload] File not found in any location");
                sendResponse(outputStream, "404 Not Found", "application/json",
                        "{\"error\":\"Document file not found: " + documentFilename + "\"}");
                return;
            }

            // Read file content
            String documentContent;
            try {
                documentContent = new String(Files.readAllBytes(documentFile.toPath()), "UTF-8");
            } catch (IOException e) {
                System.err.println("[handleDocumentDownload] Error reading file: " + e.getMessage());
                sendResponse(outputStream, "500 Internal Server Error", "application/json",
                        "{\"error\":\"Error reading document file: " + escapeJsonString(e.getMessage()) + "\"}");
                return;
            }

            if (documentContent.trim().isEmpty()) {
                sendResponse(outputStream, "404 Not Found", "application/json",
                        "{\"error\":\"Document file is empty\"}");
                return;
            }

            // Send file response
            byte[] content = documentContent.getBytes("UTF-8");

            String header = "HTTP/1.1 200 OK\r\n" +
                    "Content-Type: text/plain; charset=UTF-8\r\n" +
                    "Content-Disposition: attachment; filename=\"" + documentFilename + "\"\r\n" +
                    "Content-Length: " + content.length + "\r\n" +
                    "Access-Control-Allow-Origin: *\r\n" +
                    "Access-Control-Expose-Headers: Content-Disposition\r\n\r\n";

            outputStream.write(header.getBytes("UTF-8"));
            outputStream.write(content);
            outputStream.flush();

        } catch (Exception e) {
            System.err.println("[handleDocumentDownload] Exception: " + e.getMessage());
            e.printStackTrace();
            try {
                sendResponse(outputStream, "500 Internal Server Error", "application/json",
                        "{\"error\":\"Internal server error: " + escapeJsonString(e.getMessage()) + "\"}");
            } catch (IOException ioException) {
                System.err.println("[handleDocumentDownload] Error sending error response: " + ioException.getMessage());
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
