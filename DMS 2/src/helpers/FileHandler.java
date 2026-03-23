package helpers;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import models.VehicleMaintenanceRecord;

public class FileHandler {

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Reads records from the text file, parses valid rows, and returns them as objects.
    */
    public static ArrayList<VehicleMaintenanceRecord> readRecords(File file) {
        ArrayList<VehicleMaintenanceRecord> loaded = new ArrayList<>();
        Set<Integer> seenRecordIds = new HashSet<>();
        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty())
                    continue;

                // recordId-vehicleModel-licensePlate-serviceType-serviceDate-mileage-serviceCost-serviceCenter-nextServiceDue-notes
                String[] parts = line.split("-", 10);
                if (parts.length != 10) {
                    continue;
                }

                try {
                    int recordId = Integer.parseInt(parts[0].trim());
                    if (recordId <= 0 || seenRecordIds.contains(recordId)) {
                        continue;
                    }

                    String vehicleModel = parts[1].trim();
                    String licensePlate = parts[2].trim();
                    String serviceType = parts[3].trim();
                    LocalDate serviceDate = Helper.parseValidatedDate(parts[4].trim());
                    int mileage = Integer.parseInt(parts[5].trim());
                    double serviceCost = Double.parseDouble(parts[6].trim());
                    if (serviceDate == null || mileage < 0 || serviceCost < 0) {
                        continue;
                    }

                    String serviceCenter = parts[7].trim();
                    LocalDate nextServiceDue = Helper.parseValidatedDate(parts[8].trim());
                    if (nextServiceDue == null || nextServiceDue.isBefore(serviceDate)) {
                        continue;
                    }
                    String notes = parts[9].trim();

                    loaded.add(new VehicleMaintenanceRecord(
                            recordId,
                            vehicleModel,
                            licensePlate,
                            serviceType,
                            serviceDate,
                            mileage,
                            serviceCost,
                            serviceCenter,
                            nextServiceDue,
                            notes));
                    seenRecordIds.add(recordId);
                } catch (NumberFormatException | DateTimeParseException e) {
                    // skip malformed rows and continue
                    continue;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: Could not find file: " + file.getAbsolutePath());
        }

        return loaded;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Writes all in-memory maintenance records to the text file in database format.
    */
    public static void writeRecords(String filePath, ArrayList<VehicleMaintenanceRecord> records) {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try (PrintWriter out = new PrintWriter(new FileWriter(filePath))) {
            for (VehicleMaintenanceRecord record : records) {
                out.println(
                        record.getRecordId() + "-" +
                                record.getVehicleModel() + "-" +
                                record.getLicensePlate() + "-" +
                                record.getServiceType() + "-" +
                                record.getServiceDate().format(dateFormat) + "-" +
                                record.getMileage() + "-" +
                                String.format("%.2f", record.getServiceCost()) + "-" +
                                record.getServiceCenter() + "-" +
                                record.getNextServiceDue().format(dateFormat) + "-" +
                                record.getNotes());
            }
        } catch (IOException e) {
            System.out.println("ERROR: Could not write to file: " + filePath);
        }
    }

}
