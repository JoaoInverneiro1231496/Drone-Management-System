package shodrone.customer.app.server.application;

import java.io.IOException;
import java.io.OutputStream;

public interface HTTPServerHandler {

    void sendResponse(OutputStream outputStream, String status, String contentType, String body) throws IOException;

    void sendResponse(OutputStream outputStream, String status, String contentType, byte[] content) throws IOException;

    String escapeJsonString(String input);

    String extractJsonValue(String json, String key);

}
