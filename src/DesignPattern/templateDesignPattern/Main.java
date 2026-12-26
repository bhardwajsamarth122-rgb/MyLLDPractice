package DesignPattern.templateDesignPattern;

import DesignPattern.templateDesignPattern.template.FileOperationTestCase;
import DesignPattern.templateDesignPattern.template.SortingTest;
import DesignPattern.templateDesignPattern.template.TestCase;

public class Main {
    public static void main(String[] args) {

        TestCase test = new FileOperationTestCase();

        // test.run("File Operation Test");

        TestCase test1 = new SortingTest();
        test1.run("Sorting Test");

    }
}
