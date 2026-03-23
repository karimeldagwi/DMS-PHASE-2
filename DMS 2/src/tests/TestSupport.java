package tests;

public class TestSupport {
    private static int passed = 0;
    private static int failed = 0;

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 24, 2026
     *
     * Explain: Resets test counters before a fresh test run begins.
     */
    public static void reset() {
        passed = 0;
        failed = 0;
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 24, 2026
     *
     * Explain: Prints a PASS or FAIL line for a boolean test result.
     */
    public static void assertTrue(String testName, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + testName);
        } else {
            failed++;
            System.out.println("FAIL: " + testName);
        }
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 24, 2026
     *
     * Explain: Prints the total pass/fail count after all tests finish.
     */
    public static void printSummary() {
        System.out.println();
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 24, 2026
     *
     * Explain: Returns true when all executed tests passed.
     */
    public static boolean allPassed() {
        return failed == 0;
    }
}
