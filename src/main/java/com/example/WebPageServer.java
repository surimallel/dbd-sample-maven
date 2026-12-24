package com.example;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public final class WebPageServer {
    private static final int DEFAULT_PORT = 8080;

    private WebPageServer() {
    }

    static HttpServer createServer(int port) throws IOException {
        byte[] page;
        try (InputStream resource = WebPageServer.class.getResourceAsStream("/index.html")) {
            if (resource == null) {
                throw new IOException("Missing classpath resource: /index.html");
            }
            page = resource.readAllBytes();
        }

        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);
        server.createContext("/", exchange -> {
            if (!"GET".equals(exchange.getRequestMethod())) {
                exchange.getResponseHeaders().set("Allow", "GET");
                exchange.sendResponseHeaders(405, -1);
                return;
            }

            if (!"/".equals(exchange.getRequestURI().getPath())) {
                exchange.sendResponseHeaders(404, -1);
                return;
            }

            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.getResponseHeaders().set("X-Content-Type-Options", "nosniff");
            exchange.sendResponseHeaders(200, page.length);
            try (OutputStream response = exchange.getResponseBody()) {
                response.write(page);
            }
        });
        return server;
    }

    public static void main(String[] args) throws IOException {
        if (args.length > 1) {
            throw new IllegalArgumentException("Usage: WebPageServer [port]");
        }

        int port = args.length == 0 ? DEFAULT_PORT : Integer.parseInt(args[0]);
        if (port < 0 || port > 65535) {
            throw new IllegalArgumentException("Port must be between 0 and 65535");
        }

        HttpServer server = createServer(port);
        server.start();
        System.out.println("Serving the sample page at http://localhost:" + server.getAddress().getPort());
    }
}
