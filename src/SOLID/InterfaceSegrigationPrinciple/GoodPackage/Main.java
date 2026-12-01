package SOLID.InterfaceSegrigationPrinciple.GoodPackage;

public class Main {
    static Printer printer = new Printer();
    static MultiplePurposePrinter multiplePurposePrinter = new MultiplePurposePrinter();
    public static void main(String[] args) {
        printer.print("Important Docs");
        multiplePurposePrinter.print("Important Docs");
        multiplePurposePrinter.scan();
    }
}
