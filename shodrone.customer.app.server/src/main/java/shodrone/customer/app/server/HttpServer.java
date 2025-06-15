package shodrone.customer.app.server;

import shodrone.customer.app.server.application.ClientHandler;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.infrastructure.persistence.PersistenceContext;
import shodrone.userManagement.domain.PasswordHasher;
import shodrone.userManagement.domain.ShodronePasswordPolicy;

import java.io.*;
import java.net.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HttpServer {

    private final int port;
    private static final int THREAD_POOL_SIZE = 10;

    public HttpServer(int port) {
        this.port = port;
    }

    public void start() throws IOException {
        ExecutorService threadPool = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server running on port " + port);

        while (true) {
            Socket clientSocket = serverSocket.accept();
            threadPool.execute(new ClientHandler(clientSocket));
        }
    }


    public static void main(String[] args) throws IOException {

        AuthzRegistry.configure(PersistenceContext.repositories().users(), new ShodronePasswordPolicy(),
                new PasswordHasher());

        // ----------------------------

        int port = 8081;
        new HttpServer(port).start();
    }

}