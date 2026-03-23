package models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class VehicleMaintenanceRecord {

    private int recordId;
    private String vehicleModel;
    private String licensePlate;
    private String serviceType;
    private LocalDate serviceDate;
    private int mileage;
    private double serviceCost;
    private String serviceCenter;
    private LocalDate nextServiceDue;
    private String notes;

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Creates a maintenance record object with all required fields.
    */
    public VehicleMaintenanceRecord(
            int recordId,
            String vehicleModel,
            String licensePlate,
            String serviceType,
            LocalDate serviceDate,
            int mileage,
            double serviceCost,
            String serviceCenter,
            LocalDate nextServiceDue,
            String notes) {
        this.recordId = recordId;
        this.vehicleModel = vehicleModel;
        this.licensePlate = licensePlate;
        this.serviceType = serviceType;
        this.serviceDate = serviceDate;
        this.mileage = mileage;
        this.serviceCost = serviceCost;
        this.serviceCenter = serviceCenter;
        this.nextServiceDue = nextServiceDue;
        this.notes = notes;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns the license plate value for this maintenance record.
    */
    public String getLicensePlate() {
        return licensePlate;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns the mileage at the time this service was recorded.
    */
    public int getMileage() {
        return mileage;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns the next due date for maintenance service.
    */
    public LocalDate getNextServiceDue() {
        return nextServiceDue;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns the notes attached to this maintenance record.
    */
    public String getNotes() {
        return notes;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns the unique record ID.
    */
    public int getRecordId() {
        return recordId;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns the service center where the maintenance happened.
    */
    public String getServiceCenter() {
        return serviceCenter;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns the service cost for this record.
    */
    public double getServiceCost() {
        return serviceCost;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns the date the recorded maintenance service was completed.
    */
    public LocalDate getServiceDate() {
        return serviceDate;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns the type of maintenance service performed.
    */
    public String getServiceType() {
        return serviceType;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns the vehicle model name.
    */
    public String getVehicleModel() {
        return vehicleModel;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns a formatted, printable view of the record.
    */
    @Override
    public String toString() {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format(
                "RecordId: %07d | VehicleModel: %-12s | LicensePlate: %-12s | ServiceType: %-15s | ServiceDate: %-10s | Mileage: %7d | ServiceCost: $%7.2f | ServiceCenter: %-12s | NextServiceDue: %-10s | Notes: %s\n",
                this.recordId, this.vehicleModel, this.licensePlate, this.serviceType,
                this.serviceDate.format(dateFormat),
                this.mileage, this.serviceCost, this.serviceCenter, this.nextServiceDue.format(dateFormat), this.notes);
    }

}
