package shodrone.customer.app.server.application;

import shodrone.showProposalManagement.application.ShowProposalInfoController;
import shodrone.showProposalManagement.domain.ShowProposal;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class HandleShowShowProposalsController implements HTTPServerHandler {

    protected void showProposals(OutputStream outputStream, String currentUserEmail) {
        try {
            ShowProposalInfoController controller = new ShowProposalInfoController();

            Iterable<ShowProposal> showProposals = controller.getProposals(currentUserEmail);

            List<ShowProposal> all = new ArrayList<>();
            showProposals.forEach(all::add);

            String json = all.stream()
                    .map(d -> {
                        String date = d.date() != null ? d.date().toString() : "";
                        String time = d.time() != null ? d.time().toString() : "";
                        String address = d.address() != null ? d.address().toString() : "";
                        int height = d.height() != 0 ? d.height() : 0;
                        int duration = d.duration();
                        String coordinates = d.coordinates() != null ? d.coordinates().toString() : "";

                        date = escapeJsonString(date);
                        time = escapeJsonString(time);
                        address = escapeJsonString(address);
                        coordinates = escapeJsonString(coordinates);

                        String jsonObj = String.format(
                                "{\"id\":%d,\"date\":\"%s\",\"time\":\"%s\",\"duration\":%d,\"address\":\"%s\",\"height\":%d,\"coordinates\":\"%s\"}",
                                d.identity(), date, time, duration, address, height, coordinates);

                        return jsonObj;
                    })
                    .collect(Collectors.joining(",", "[", "]"));


            String header =
                    "HTTP/1.1 200 OK\r\n" +
                            "Content-Type: application/json; charset=UTF-8\r\n" +
                            "Content-Length: " + json.getBytes("UTF-8").length + "\r\n" +
                            "Access-Control-Allow-Origin: *\r\n\r\n";

            outputStream.write(header.getBytes("UTF-8"));
            outputStream.write(json.getBytes("UTF-8"));
            outputStream.flush();

        } catch (Exception e) {
            System.err.println("[showProposals] Exception: " + e.getMessage());
            e.printStackTrace();
            try {
                String error = "{\"error\":\"" + escapeJsonString(e.getMessage()) + "\"}";
                sendResponse(outputStream, "500 Internal Server Error", "shodrone/customer/app/server/application/json", error);
            } catch (IOException ioException) {
                System.err.println("[showProposals] Error sending error response: " + ioException.getMessage());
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
