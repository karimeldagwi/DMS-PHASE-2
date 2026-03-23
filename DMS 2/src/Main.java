import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

import helpers.FileHandler;
import models.VehicleMaintenanceRecord;
import repository.VehicleMaintenanceRepository;

public class Main {
    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 9, 2026
     *
     * Explain: Runs the DMS program loop, validates file path, and routes menu
     * actions.
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // ** 1. Get the path to the database and generate a file object
        System.out.println("Please enter path to the file: ");
        String filePath = input.nextLine();
        // ! Example: File Path
        // String filePath = "src/database/records.txt";

        File file = new File(filePath);
        if (!file.exists() || !file.isFile()) {
            System.out.println("ERROR: Could not find file: " + file.getAbsolutePath());
            input.close();
            return;
        }

        // ** 1. Read all the data from the database
        ArrayList<VehicleMaintenanceRecord> records = FileHandler.readRecords(file);

        // ** 2. Pass the data to the repository to perform CRUD operations
        VehicleMaintenanceRepository repository = new VehicleMaintenanceRepository(records);

        boolean running = true;
        while (running) {
            displayMenu();
            System.out.print("Choose an option: ");
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    repository.addRecord(input);
                    // Rewrite the entire file based on changes
                    FileHandler.writeRecords(filePath, records);
                    break;
                case "2":
                    repository.deleteRecord(input);
                    // Rewrite the entire file based on changes
                    FileHandler.writeRecords(filePath, records);
                    break;
                case "3":
                    repository.updateRecord(input);
                    FileHandler.writeRecords(filePath, records);
                    break;
                case "4":
                    repository.searchRecords(input);
                    break;
                case "5":
                    repository.filterRecords(input);
                    break;
                case "6":
                    repository.generateReport();
                    break;
                case "7":
                    repository.getAllRecords();
                    break;
                case "8":
                    running = false;
                    System.out.println("Good Bye!");
                    break;
                default:
                    System.out.println("Invalid option. Choose 1-8.");
            }
            System.out.println();
        }

        input.close();
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 9, 2026
     *
     * Explain: Prints the available DMS menu options for the user.
     */
    public static void displayMenu() {
        System.out.println("==== DMS Menu ====");
        System.out.println("1) Add record");
        System.out.println("2) Remove record");
        System.out.println("3) Update record");
        System.out.println("4) Search records");
        System.out.println("5) Filter records");
        System.out.println("6) Generate report");
        System.out.println("7) Print all records");
        System.out.println("8) Exit");
        System.out.println("==================");
    }
}
