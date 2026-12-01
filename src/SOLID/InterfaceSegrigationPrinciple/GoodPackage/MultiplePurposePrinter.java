package SOLID.InterfaceSegrigationPrinciple.GoodPackage;

public class MultiplePurposePrinter implements Printable, Faxable, Scannable{
    @Override
    public void fax(String docs) {
        System.out.println("Printing : " + docs);
    }

    @Override
    public void print(String docs) {
        System.out.println("Faxing : " + docs);
    }

    @Override
    public void scan() {
        System.out.println("Scanning Started");
        try{
            Thread.sleep(1000);
        } catch (Exception e) {
        }
        System.out.println("Scanning Completed");
    }
}
