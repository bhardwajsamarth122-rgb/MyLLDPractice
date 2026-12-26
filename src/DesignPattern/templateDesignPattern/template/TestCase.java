package DesignPattern.templateDesignPattern.template;

public abstract class TestCase {

    protected void setUp() throws Exception{}

    protected abstract void execute() throws Exception;

    // used by execute function in the Implementations ->
    protected final void verify(boolean condition, String message ) {
        if(!condition) {
            throw new AssertionError(message);
        }
    }

    protected void tearDown() throws Exception{}

    protected final void record(
            boolean result, String testCaseName
    ) {
        String output = result ? "Pass" : "Fail";
        System.out.println(testCaseName + " : " + output);
    }

    public void run(String testCaseName) {
        boolean passed = false;
        try{
            setUp();

          /*
           // I've Checked if the file created or not .
          try{
                Thread.sleep(10000);
            } catch (Exception e) {
                System.out.println("No Tension");
            } */
            execute();
            passed = true;
        } catch (Exception | AssertionError e) {
            System.out.println("Error" + " : " + e.getMessage());
        } finally {
            try{
                tearDown();
            } catch (Exception e) {
                passed = false;
                System.out.println("Clean Failed : " + e.getMessage());
            }
        }
        record(passed, testCaseName);
    }
}
