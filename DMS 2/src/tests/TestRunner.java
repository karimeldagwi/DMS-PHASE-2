package tests;

import tests.CalculationTests;
import tests.FileHandlerTests;
import tests.RepositoryTests;

public class TestRunner {
    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 24, 2026
     *
     * Explain: Runs all non-JUnit test classes and prints a simple summary.
     */
    public static void main(String[] args) {
        System.out.println("=== Running DMS Tests ===");
        System.out.println();
        TestSupport.reset();

        RepositoryTests.runAll();
        FileHandlerTests.runAll();
        CalculationTests.runAll();

        TestSupport.printSummary();
        System.out.println();
        System.out.println(TestSupport.allPassed() ? "=== Test Run Complete: PASS ===" : "=== Test Run Complete: FAIL ===");
    }
}
