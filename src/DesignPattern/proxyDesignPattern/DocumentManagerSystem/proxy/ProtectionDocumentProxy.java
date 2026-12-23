package DesignPattern.proxyDesignPattern.DocumentManagerSystem.proxy;

import DesignPattern.proxyDesignPattern.DocumentManagerSystem.document.Document;
import DesignPattern.proxyDesignPattern.DocumentManagerSystem.document.RealDocument;
import DesignPattern.proxyDesignPattern.DocumentManagerSystem.role.Role;

import java.io.IOException;

public class ProtectionDocumentProxy implements Document {
    private Document document;
    private final String fileName;
    private final Role role;

    public ProtectionDocumentProxy(String fileName, Role role) {
        this.fileName = fileName;
        this.role = role;
    }
    @Override
    public String read() throws IOException {
        if(role != Role.HR) {
            throw new SecurityException("Access Denied");
        }
        if(document == null) {
            document = new RealDocument(fileName);
        }
        return document.read();
    }
}
