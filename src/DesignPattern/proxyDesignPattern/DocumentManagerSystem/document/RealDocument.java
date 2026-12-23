package DesignPattern.proxyDesignPattern.DocumentManagerSystem.document;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class RealDocument implements Document {

    private String content;

    public RealDocument(String fileName) throws IOException {
        this.content = loadFromDisk(fileName);
    }

    private String loadFromDisk(String fileName) throws IOException {
        System.out.println("Reading file " + fileName + " from Disk...");

        System.out.println("Working Directory: " +
                System.getProperty("user.dir"));

        System.out.println("Absolute Path: " +
                Paths.get(fileName).toAbsolutePath());

        System.out.println("File Exists: " +
                Files.exists(Paths.get(fileName)));

        return new String(
                Files.readAllBytes(Paths.get(fileName)),
                StandardCharsets.UTF_8
        );

    }

    @Override
    public String read() {
        return content;
    }
}
