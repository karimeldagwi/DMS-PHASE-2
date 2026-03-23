package tests;

import java.io.File;
import java.util.ArrayList;

import helpers.FileHandler;
import models.VehicleMaintenanceRecord;

public class FileHandlerTests {
    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 24, 2026
     *
     * Explain: Runs file-loading tests against sample fixture files.
     */
    public static void runAll() {
        System.out.println("[FileHandlerTests]");
        testOpenValidFile();
        testSkipInvalidRows();
        System.out.println();
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 24, 2026
     *
     * Explain: Verifies that a valid fixture file can be opened and loaded into
     * memory.
     */
    private static void testOpenValidFile() {
        File file = new File("tests/fixtures/valid-records.txt");
        ArrayList<VehicleMaintenanceRecord> records = FileHandler.readRecords(file);

        TestSupport.assertTrue(
                "Open valid file",
                file.exists() &&
                        records.size() == 3 &&
                        records.get(0).getRecordId() == 1 &&
                        records.get(2).getVehicleModel().equals("Accord"));
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 24, 2026
     *
     * Explain: Verifies that duplicate, malformed, and invalid rows are skipped
     * while reading the file.
     */
    private static void testSkipInvalidRows() {
        File file = new File("tests/fixtures/invalid-records.txt");
        ArrayList<VehicleMaintenanceRecord> records = FileHandler.readRecords(file);

        TestSupport.assertTrue(
                "Skip duplicate and malformed rows while reading file",
                records.size() == 1 &&
                        records.get(0).getRecordId() == 1);
    }
}
