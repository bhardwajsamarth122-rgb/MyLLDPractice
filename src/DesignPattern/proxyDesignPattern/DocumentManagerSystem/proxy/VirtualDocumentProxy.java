package DesignPattern.proxyDesignPattern.DocumentManagerSystem.proxy;

import DesignPattern.proxyDesignPattern.DocumentManagerSystem.document.Document;
import DesignPattern.proxyDesignPattern.DocumentManagerSystem.document.RealDocument;

import java.io.IOException;

public class VirtualDocumentProxy implements Document {

    private volatile RealDocument realDocument;
    private final String fileName;

    public VirtualDocumentProxy (String fileName) {
        this.fileName = fileName;
    }

    @Override
    public String read() throws IOException {
        if(realDocument == null) {
            realDocument = new RealDocument(fileName);
        }
        return realDocument.read();
    }
}
