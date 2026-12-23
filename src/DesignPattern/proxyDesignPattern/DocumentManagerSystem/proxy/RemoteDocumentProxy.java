package DesignPattern.proxyDesignPattern.DocumentManagerSystem.proxy;

import DesignPattern.proxyDesignPattern.DocumentManagerSystem.document.Document;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

public class RemoteDocumentProxy implements Document {

    // Remote Proxy: represents a document hosted on another server.

        private final String endpoint;

        public RemoteDocumentProxy(String endpoint) {
            this.endpoint = endpoint;
        }
        @Override
        public String read() throws IOException {
            System.out.println("Fetching document from remote server...");

            HttpURLConnection connection = (HttpURLConnection) new URL(endpoint).openConnection();

            connection.setConnectTimeout(3000);
            connection.setReadTimeout(3000);

            try(BufferedReader reader = new BufferedReader(
                    new InputStreamReader(
                            connection.getInputStream(),
                            StandardCharsets.UTF_8
                    )
            )) {
                return reader.lines().collect(Collectors.joining("\n"));
            } finally {
                connection.disconnect();
            }

        }
    }

