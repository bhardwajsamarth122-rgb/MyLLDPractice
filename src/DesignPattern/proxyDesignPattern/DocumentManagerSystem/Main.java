package DesignPattern.proxyDesignPattern.DocumentManagerSystem;

import DesignPattern.proxyDesignPattern.DocumentManagerSystem.document.Document;
import DesignPattern.proxyDesignPattern.DocumentManagerSystem.proxy.ProtectionDocumentProxy;
import DesignPattern.proxyDesignPattern.DocumentManagerSystem.proxy.RemoteDocumentProxy;
import DesignPattern.proxyDesignPattern.DocumentManagerSystem.proxy.VirtualDocumentProxy;
import DesignPattern.proxyDesignPattern.DocumentManagerSystem.role.Role;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        String fileName = "src/DesignPattern/proxyDesignPattern/DocumentManagerSystem/document/Salary-Report.txt";

        System.out.println("<---------------------------- Virtual Document Proxy ---------------------------->");

        Document document = new VirtualDocumentProxy(fileName);
        // Load From Disk only called Once :
       System.out.println(document.read()); // Load From Disk Called
//        System.out.println(document.read()); // Not Called

//        System.out.println("<---------------------------- Protection Document Proxy ---------------------------->");

        Document protectedDocument1 = new ProtectionDocumentProxy(fileName, Role.EMPLOYEE);
//        System.out.println(protectedDocument1.read()); // throw an error
        Document protectedDocument2 = new ProtectionDocumentProxy(fileName, Role.HR);
//        System.out.println(protectedDocument2.read()); // Load from disk
//        System.out.println(protectedDocument2.read()); // sending already loaded document

        System.out.println("<---------------------------- Remote Document Proxy ---------------------------->");

        Document remoteProxy =
                new RemoteDocumentProxy(
                        "https://jsonplaceholder.typicode.com/posts/1"
                );

        System.out.println(remoteProxy.read());


    }
}
