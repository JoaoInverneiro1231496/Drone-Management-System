package application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.customerManagement.application.CustomerManagementService;
import shodrone.customerManagement.domain.Customer;
import shodrone.customerManagement.repositories.CustomerRepository;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.showProposalManagement.application.ShowProposalManagementService;
import shodrone.showProposalManagement.domain.ShowProposal;
import shodrone.showProposalManagement.repositories.ShowProposalRepository;
import shodrone.userManagement.domain.ShodroneRoles;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Optional;

public class HandleAcceptDeclineProposal implements HTTPServerHandler {

    protected void handleProposalAction(String path, OutputStream outputStream) {
        try {
            System.out.println("[handleProposalAction] Processing path: " + path);

            String[] pathParts = path.split("/");
            if (pathParts.length != 4) {
                System.out.println("[handleProposalAction] ERROR: Invalid path format - expected 4 parts, got " + pathParts.length);
                sendResponse(outputStream, "400 Bad Request", "application/json", "{\"error\":\"Invalid path format\"}");
                return;
            }

            long proposalId;
            try {
                proposalId = Long.parseLong(pathParts[2]);
            } catch (NumberFormatException e) {
                System.out.println("[handleProposalAction] ERROR: Invalid proposal ID format: " + pathParts[2]);
                sendResponse(outputStream, "400 Bad Request", "application/json", "{\"error\":\"Invalid proposal ID\"}");
                return;
            }

            String action = pathParts[3];
            if (!action.equals("accept") && !action.equals("reject")) {
                System.out.println("[handleProposalAction] ERROR: Invalid action: " + action);
                sendResponse(outputStream, "400 Bad Request", "application/json", "{\"error\":\"Invalid action. Use 'accept' or 'reject'\"}");
                return;
            }

            System.out.println("[handleProposalAction] Proposal ID: " + proposalId + ", Action: " + action);

            // Get services and repositories
            AuthorizationService authz = AuthzRegistry.authorizationService();
            ShowProposalRepository repo = PersistenceContext.repositories().showProposals();
            ShowProposalManagementService svc = new ShowProposalManagementService(null, repo);
            CustomerRepository crepo = PersistenceContext.repositories().customers();
            CustomerManagementService csvc = new CustomerManagementService(null, crepo);

            System.out.println("[handleProposalAction] Services initialized");

            // Ensure user is authenticated and has proper role
            try {
                authz.ensureAuthenticatedUserHasAnyOf(ShodroneRoles.POWER_USER, ShodroneRoles.CUSTOMER);
                System.out.println("[handleProposalAction] User authentication verified");
            } catch (Exception e) {
                System.out.println("[handleProposalAction] ERROR: Authentication failed: " + e.getMessage());
                sendResponse(outputStream, "403 Forbidden", "application/json", "{\"error\":\"Authentication failed: " + escapeJsonString(e.getMessage()) + "\"}");
                return;
            }

            SystemUser author = authz.session().get().authenticatedUser();
            System.out.println("[handleProposalAction] Authenticated user: " + author.username());

            Customer customer = csvc.customerByUser(author);
            if (customer == null) {
                System.out.println("[handleProposalAction] ERROR: No customer associated with user: " + author.username());
                sendResponse(outputStream, "403 Forbidden", "application/json", "{\"error\":\"No customer associated with user\"}");
                return;
            }

            System.out.println("[handleProposalAction] Customer found: " + customer.identity());

            // Find the proposal
            Optional<ShowProposal> proposalOpt = repo.ofIdentity(proposalId);
            if (!proposalOpt.isPresent()) {
                System.out.println("[handleProposalAction] ERROR: Proposal not found: " + proposalId);
                sendResponse(outputStream, "404 Not Found", "application/json", "{\"error\":\"Proposal not found\"}");
                return;
            }

            ShowProposal proposal = proposalOpt.get();
            System.out.println("[handleProposalAction] Proposal found: " + proposal.identity());
            System.out.println("[handleProposalAction] Current proposal status: " + proposal.status());

            // Check if proposal is TESTED
            String currentStatus = proposal.status();
            if (!"Sent".equals(currentStatus)) {
                System.out.println("[handleProposalAction] ERROR: Proposal is not in OPEN/TESTED status. Current: " + currentStatus);
                sendResponse(outputStream, "400 Bad Request", "application/json",
                        "{\"error\":\"Proposal is not in OPEN/TESTED status. Current status: " + currentStatus + "\"}");
                return;
            }

            System.out.println("[handleProposalAction] Proposal status check passed");


            // Perform the action
            try {
                System.out.println("[handleProposalAction] Attempting to " + action + " proposal...");

                if ("accept".equals(action)) {
                    svc.acceptProposal(proposal);
                    System.out.println("[handleProposalAction] Proposal.accept() called successfully");
                } else {
                    svc.declineProposal(proposal);
                    System.out.println("[handleProposalAction] Proposal.decline() called successfully");
                }

                System.out.println("[handleProposalAction] New proposal status: " + proposal.status());

                // Save the updated proposal
                System.out.println("[handleProposalAction] Saving proposal to repository...");
                repo.save(proposal);
                System.out.println("[handleProposalAction] Proposal saved successfully");

                // Send success response
                String response = String.format("{\"message\":\"Proposal %d has been %s successfully\",\"status\":\"%s\"}",
                        proposalId, action + "ed", proposal.status());
                System.out.println("[handleProposalAction] Sending success response: " + response);
                sendResponse(outputStream, "200 OK", "application/json", response);

            } catch (Exception e) {
                System.err.println("[handleProposalAction] ERROR performing action: " + e.getMessage());
                e.printStackTrace();
                sendResponse(outputStream, "500 Internal Server Error", "application/json",
                        "{\"error\":\"Failed to " + action + " proposal: " + escapeJsonString(e.getMessage()) + "\"}");
            }

        } catch (Exception e) {
            System.err.println("[handleProposalAction] UNEXPECTED Exception: " + e.getMessage());
            e.printStackTrace();
            try {
                sendResponse(outputStream, "500 Internal Server Error", "application/json",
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
