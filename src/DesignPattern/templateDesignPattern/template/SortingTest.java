package DesignPattern.templateDesignPattern.template;

import java.util.Arrays;

public class SortingTest extends TestCase {

    private int[] numbers;

    @Override
    protected void setUp() {
        numbers = new int[]{3, 1, 2};
    }

    @Override
    protected void execute() throws Exception {
        Arrays.sort(numbers);

        verify(
                Arrays.equals(numbers, new int[]{1, 2, 3}),
                "Sorting failed"
        );
    }

}