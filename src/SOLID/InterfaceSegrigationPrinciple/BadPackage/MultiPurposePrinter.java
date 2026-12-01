package SOLID.InterfaceSegrigationPrinciple.BadPackage;

public class MultiPurposePrinter implements OfficeMachine {

    @Override
    public void print(String docs) {
        System.out.println(docs);
    }

    @Override
    public void scan() {
        System.out.println("Document Scanned");
    }

    @Override
    public void fax(String docs) {
        System.out.println("Faxed : " + docs);
    }
}
