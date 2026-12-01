package SOLID.InterfaceSegrigationPrinciple.BadPackage;

public class Main {
    static OfficeMachine machine = new Printer();
    public static void main(String[] args) {
        machine.print("Samarth da Docs");
        machine.fax("samarth da fax");
    }
}
