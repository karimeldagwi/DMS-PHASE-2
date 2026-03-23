package repository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

import helpers.Calculation;
import helpers.Helper;
import models.VehicleMaintenanceRecord;

public class VehicleMaintenanceRepository {
    private ArrayList<VehicleMaintenanceRecord> data;

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 9, 2026
     * 
     * Explain: Initializes the repository with the in-memory record list.
     */
    public VehicleMaintenanceRepository(ArrayList<VehicleMaintenanceRecord> data) {
        this.data = data;
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 9, 2026
     * 
     * Explain: Prints all maintenance records, or a message when no data exists.
     */
    public void getAllRecords() {
        if (this.data.isEmpty()) {
            System.out.println("No records available.");
            return;
        }

        for (VehicleMaintenanceRecord record : this.data) {
            System.out.println(record);
        }
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 9, 2026
     * 
     * Explain: Reads input from the user, validates fields, and adds a new
     * maintenance record.
     */
    public void addRecord(Scanner input) {
        int recordId = Helper.readInt(
                input,
                "Enter record id: ",
                "Invalid record id. Please enter a whole number.");
        while (recordId <= 0) {
            System.out.println("Record id must be greater than 0.");
            recordId = Helper.readInt(
                    input,
                    "Enter record id: ",
                    "Invalid record id. Please enter a whole number.");
        }
        if (_findRecordIndexById(recordId) != -1) {
            System.out.println("A record with that id already exists.");
            return;
        }

        System.out.println("Enter vehicle model: ");
        String vehicleModel = input.nextLine();

        System.out.println("Enter license plate number [ABC123]: ");
        String licensePlate = input.nextLine();
        while (!Helper.licensePlateFormatCheck(licensePlate)) {
            System.out.println("Invalid license plate format. Use [ABC123]: ");
            licensePlate = input.nextLine();
        }

        System.out.println("Enter service type like oil change: ");
        String serviceType = input.nextLine();

        System.out.println("Enter service date [dd/MM/yyyy]: ");
        String serviceDateInput = input.nextLine();
        LocalDate serviceDate = Helper.parseValidatedDate(serviceDateInput);
        while (serviceDate == null) {
            System.out.println("Invalid service date. Use [dd/MM/yyyy]. " + Helper.getDateYearRangeMessage());
            serviceDateInput = input.nextLine();
            serviceDate = Helper.parseValidatedDate(serviceDateInput);
        }

        int mileage = Helper.readNonNegativeInt(
                input,
                "Enter mileage: ",
                "Invalid mileage. Please enter a whole number.");

        double serviceCost = Helper.readNonNegativeDouble(
                input,
                "Enter service cost: ",
                "Invalid service cost. Please enter a number.");

        System.out.println("Enter service center: ");
        String serviceCenter = input.nextLine();

        System.out.println("Enter next service due [dd/MM/yyyy]: ");
        String nextServiceDueInput = input.nextLine();
        LocalDate nextServiceDue = Helper.parseValidatedDate(nextServiceDueInput);
        while (nextServiceDue == null || nextServiceDue.isBefore(serviceDate)) {
            if (nextServiceDue == null) {
                System.out.println(
                        "Invalid next service date. Use [dd/MM/yyyy]. " + Helper.getDateYearRangeMessage());
            } else {
                System.out.println("Next service due must be on or after the service date.");
            }
            nextServiceDueInput = input.nextLine();
            nextServiceDue = Helper.parseValidatedDate(nextServiceDueInput);
        }

        System.out.println("Enter notes: ");
        String notes = input.nextLine();

        VehicleMaintenanceRecord record = new VehicleMaintenanceRecord(
                recordId,
                vehicleModel,
                licensePlate,
                serviceType,
                serviceDate,
                mileage,
                serviceCost,
                serviceCenter,
                nextServiceDue,
                notes);

        if (addRecord(record)) {
            System.out.println("Record added successfully.");
        } else {
            System.out.println("A record with that id already exists.");
        }
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 9, 2026
     * 
     * Explain: Updates an existing record by ID using validated user input.
     */
    public void updateRecord(Scanner input) {
        int recordId = Helper.readInt(
                input,
                "Enter record id to update: ",
                "Invalid record id. Please enter a whole number.");

        int index = _findRecordIndexById(recordId);
        if (index == -1) {
            System.out.println("Record not found.");
            return;
        }

        System.out.println("Enter vehicle model: ");
        String vehicleModel = input.nextLine();

        System.out.println("Enter license plate number [ABC123]: ");
        String licensePlate = input.nextLine();
        while (!Helper.licensePlateFormatCheck(licensePlate)) {
            System.out.println("Invalid license plate format. Use [ABC123]: ");
            licensePlate = input.nextLine();
        }

        System.out.println("Enter service type like oil change: ");
        String serviceType = input.nextLine();

        System.out.println("Enter service date [dd/MM/yyyy]: ");
        String serviceDateInput = input.nextLine();
        LocalDate serviceDate = Helper.parseValidatedDate(serviceDateInput);
        while (serviceDate == null) {
            System.out.println("Invalid service date. Use [dd/MM/yyyy]. " + Helper.getDateYearRangeMessage());
            serviceDateInput = input.nextLine();
            serviceDate = Helper.parseValidatedDate(serviceDateInput);
        }

        int mileage = Helper.readNonNegativeInt(
                input,
                "Enter mileage: ",
                "Invalid mileage. Please enter a whole number.");

        double serviceCost = Helper.readNonNegativeDouble(
                input,
                "Enter service cost: ",
                "Invalid service cost. Please enter a number.");

        System.out.println("Enter service center: ");
        String serviceCenter = input.nextLine();

        System.out.println("Enter next service due [dd/MM/yyyy]: ");
        String nextServiceDueInput = input.nextLine();
        LocalDate nextServiceDue = Helper.parseValidatedDate(nextServiceDueInput);
        while (nextServiceDue == null || nextServiceDue.isBefore(serviceDate)) {
            if (nextServiceDue == null) {
                System.out.println(
                        "Invalid next service date. Use [dd/MM/yyyy]. " + Helper.getDateYearRangeMessage());
            } else {
                System.out.println("Next service due must be on or after the service date.");
            }
            nextServiceDueInput = input.nextLine();
            nextServiceDue = Helper.parseValidatedDate(nextServiceDueInput);
        }

        System.out.println("Enter notes: ");
        String notes = input.nextLine();

        VehicleMaintenanceRecord updatedRecord = new VehicleMaintenanceRecord(
                recordId,
                vehicleModel,
                licensePlate,
                serviceType,
                serviceDate,
                mileage,
                serviceCost,
                serviceCenter,
                nextServiceDue,
                notes);

        if (updateRecord(updatedRecord)) {
            System.out.println("Record updated successfully.");
        } else {
            System.out.println("Record not found.");
        }
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 9, 2026
     * 
     * Explain: Deletes a maintenance record that matches the provided record ID.
     */
    public void deleteRecord(Scanner input) {
        int recordId = Helper.readInt(
                input,
                "Enter record id to delete: ",
                "Invalid record id. Please enter a whole number.");

        if (deleteRecordById(recordId)) {
            System.out.println("Record deleted successfully.");
        } else {
            System.out.println("Record not found.");
        }
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 24, 2026
     * 
     * Explain: Adds a record directly to the repository when the record ID does
     * not already exist.
     */
    public boolean addRecord(VehicleMaintenanceRecord record) {
        if (record == null || _findRecordIndexById(record.getRecordId()) != -1) {
            return false;
        }

        this.data.add(record);
        return true;
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 24, 2026
     * 
     * Explain: Removes a record by ID and reports whether the operation
     * succeeded.
     */
    public boolean deleteRecordById(int recordId) {
        int index = _findRecordIndexById(recordId);
        if (index == -1) {
            return false;
        }

        this.data.remove(index);
        return true;
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 24, 2026
     * 
     * Explain: Replaces an existing record that matches the provided record ID.
     */
    public boolean updateRecord(VehicleMaintenanceRecord updatedRecord) {
        if (updatedRecord == null) {
            return false;
        }

        int index = _findRecordIndexById(updatedRecord.getRecordId());
        if (index == -1) {
            return false;
        }

        this.data.set(index, updatedRecord);
        return true;
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 9, 2026
     * 
     * Explain: Searches records by vehicle model, license plate, or service type
     * text.
     */
    public void searchRecords(Scanner input) {
        System.out.println("Search is automatic based on:");
        System.out.println("1. Vehicle Model");
        System.out.println("2. License Plate");
        System.out.println("3. Service Type");
        System.out.println("Enter search text: ");
        String searchText = input.nextLine().trim().toLowerCase();

        boolean found = false;
        for (VehicleMaintenanceRecord record : this.data) {
            boolean vehicleMatch = record.getVehicleModel() != null &&
                    record.getVehicleModel().toLowerCase().contains(searchText);
            boolean plateMatch = record.getLicensePlate() != null &&
                    record.getLicensePlate().toLowerCase().contains(searchText);
            boolean serviceTypeMatch = record.getServiceType() != null &&
                    record.getServiceType().toLowerCase().contains(searchText);

            if (vehicleMatch || plateMatch || serviceTypeMatch) {
                System.out.println(record);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching records found.");
        }
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 9, 2026
     * 
     * Explain: Filters records using optional date range, vehicle model, and
     * service type criteria.
     */
    public void filterRecords(Scanner input) {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Enter start date [dd/MM/yyyy] (or press Enter to skip): ");
        String startDateInput = input.nextLine();
        while (!startDateInput.isBlank() && !Helper.dateFormatCheck(startDateInput)) {
            System.out.println("Invalid date format. Use [dd/MM/yyyy]: ");
            startDateInput = input.nextLine();
        }
        LocalDate startDate = startDateInput.isBlank() ? null : LocalDate.parse(startDateInput, dateFormat);

        System.out.println("Enter end date [dd/MM/yyyy] (or press Enter to skip): ");
        String endDateInput = input.nextLine();
        while (!endDateInput.isBlank() && !Helper.dateFormatCheck(endDateInput)) {
            System.out.println("Invalid date format. Use [dd/MM/yyyy]: ");
            endDateInput = input.nextLine();
        }
        LocalDate endDate = endDateInput.isBlank() ? null : LocalDate.parse(endDateInput, dateFormat);

        if (startDate != null && endDate != null && endDate.isBefore(startDate)) {
            System.out.println("End date must be on or after start date.");
            return;
        }

        System.out.println("Enter vehicle model filter (or press Enter to skip): ");
        String vehicleFilter = input.nextLine().trim().toLowerCase();

        System.out.println("Enter service type filter (or press Enter to skip): ");
        String serviceTypeFilter = input.nextLine().trim().toLowerCase();

        boolean found = false;
        for (VehicleMaintenanceRecord record : this.data) {
            boolean startDateMatch = startDate == null || !record.getServiceDate().isBefore(startDate);
            boolean endDateMatch = endDate == null || !record.getServiceDate().isAfter(endDate);
            boolean vehicleMatch = vehicleFilter.isEmpty() ||
                    (record.getVehicleModel() != null &&
                            record.getVehicleModel().toLowerCase().contains(vehicleFilter));
            boolean serviceTypeMatch = serviceTypeFilter.isEmpty() ||
                    (record.getServiceType() != null &&
                            record.getServiceType().toLowerCase().contains(serviceTypeFilter));

            if (startDateMatch && endDateMatch && vehicleMatch && serviceTypeMatch) {
                System.out.println(record);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching records found.");
        }
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 9, 2026
     * 
     * Explain: Generates and prints a formatted maintenance report from calculation
     * helper methods.
     */
    public void generateReport() {
        if (this.data.isEmpty()) {
            System.out.println("=== Maintenance Report ===");
            System.out.println("No records available.");
            return;
        }

        Calculation calculation = new Calculation(this.data);
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        HashMap<String, Double> totalCostByVehicle = calculation.getTotalCostByVehicle();
        HashMap<String, HashMap<String, Double>> categoryCostByVehicle = calculation.getCostByVehicleCategory();
        HashMap<String, Integer> vehicleServiceCount = calculation.getServiceCount();
        HashMap<String, Double> serviceDistribution = calculation.getServiceTypeDistribution();
        List<VehicleMaintenanceRecord> upcomingServices = calculation.getUpcomingServicesAlert();

        System.out.println("=== Maintenance Report ===");
        System.out.println("Generated on: " + LocalDate.now().format(dateFormat));
        System.out.println();

        System.out.println("1.1) Total Maintenance Cost by Vehicle");
        for (Map.Entry<String, Double> entry : new TreeMap<>(totalCostByVehicle).entrySet()) {
            System.out.printf("   - %-20s : %.2f%n", entry.getKey(), entry.getValue());
        }
        System.out.println();

        System.out.println("1.2) Cost Breakdown by Vehicle and Service Category");
        for (Map.Entry<String, HashMap<String, Double>> vehicleEntry : new TreeMap<>(categoryCostByVehicle)
                .entrySet()) {
            System.out.println("   " + vehicleEntry.getKey() + ":");
            for (Map.Entry<String, Double> categoryEntry : new TreeMap<>(vehicleEntry.getValue()).entrySet()) {
                System.out.printf("      * %-18s : %.2f%n", categoryEntry.getKey(), categoryEntry.getValue());
            }
        }
        System.out.println();

        System.out.println("2) Service Count Metrics");
        for (Map.Entry<String, Integer> entry : new TreeMap<>(vehicleServiceCount).entrySet()) {
            System.out.printf("   - %-20s : %2d%n", entry.getKey(), entry.getValue());
        }

        System.out.println();

        System.out.println("3) Service Type Distribution");
        for (Map.Entry<String, Double> entry : new TreeMap<>(serviceDistribution).entrySet()) {
            System.out.printf("   - %-20s : %.2f%%%n", entry.getKey(), entry.getValue());
        }
        System.out.println();

        System.out.println("4) Upcoming Services Alert (Next 7 Days)");
        if (upcomingServices.isEmpty()) {
            System.out.println("   No services due in the next 7 days.");
            return;
        }

        for (VehicleMaintenanceRecord record : upcomingServices) {
            System.out.printf("   - ID:%d | Vehicle:%s | Plate:%s | Service:%s | Due:%s%n",
                    record.getRecordId(),
                    record.getVehicleModel(),
                    record.getLicensePlate(),
                    record.getServiceType(),
                    record.getNextServiceDue().format(dateFormat));
        }
    }

    /*
     * Name: Karim Eldagwi
     * Classname: CEN-3024C
     * Date: March 9, 2026
     * 
     * Explain: Finds the array index of a record by record ID, or returns -1 if not
     * found.
     */
    private int _findRecordIndexById(int recordId) {
        for (int i = 0; i < this.data.size(); i++) {
            if (this.data.get(i).getRecordId() == recordId) {
                return i;
            }
        }
        return -1;
    }

}
