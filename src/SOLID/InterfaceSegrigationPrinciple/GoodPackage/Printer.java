package SOLID.InterfaceSegrigationPrinciple.GoodPackage;

public class Printer implements Printable{
    @Override
    public void print(String docs) {
        System.out.println("Printing : " + docs);
    }
}
