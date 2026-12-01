package SOLID.InterfaceSegrigationPrinciple.BadPackage;

public class Printer implements OfficeMachine {
    @Override
    public void print(String docs) {
        System.out.println(docs);
    }

    @Override
    public void scan() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void fax(String docs) {
        throw new UnsupportedOperationException();
    }
}
