package DesignPattern.templateDesignPattern;

import DesignPattern.templateDesignPattern.template.FileOperationTestCase;
import DesignPattern.templateDesignPattern.template.TestCase;

public class Main {
    public static void main(String[] args) {

        TestCase test = new FileOperationTestCase();

        test.run("File Operation Test");
    }
}
