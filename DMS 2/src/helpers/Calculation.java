package helpers;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import models.VehicleMaintenanceRecord;

public class Calculation {
    private ArrayList<VehicleMaintenanceRecord> data;

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Initializes calculation helper with the current maintenance records.
    */
    public Calculation(ArrayList<VehicleMaintenanceRecord> data) {
        this.data = data;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Calculates total service cost grouped by vehicle model.
    */
    public HashMap<String, Double> getTotalCostByVehicle() {
        HashMap<String, Double> map = new HashMap<>();
        for (VehicleMaintenanceRecord record : data) {
            String key = record.getVehicleModel();
            if (map.containsKey(key)) {
                map.put(key, map.get(key) + record.getServiceCost());
            } else {
                map.put(key, record.getServiceCost());
            }
        }

        return map;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Calculates service cost breakdown by vehicle model and service category.
    */
    public HashMap<String, HashMap<String, Double>> getCostByVehicleCategory() {
        HashMap<String, HashMap<String, Double>> vehicleMap = new HashMap<>();

        for (VehicleMaintenanceRecord record : data) {
            String vehicle = record.getVehicleModel();
            if (vehicleMap.containsKey(vehicle)) {
                HashMap<String, Double> serviceMap = vehicleMap.get(vehicle);
                String category = record.getServiceType();
                double cost = record.getServiceCost();
                if (serviceMap.containsKey(category)) {
                    serviceMap.put(category, serviceMap.get(category) + cost);
                } else {
                    serviceMap.put(category, cost);

                }
            } else {
                HashMap<String, Double> serviceMap = new HashMap<>();
                serviceMap.put(record.getServiceType(), record.getServiceCost());
                vehicleMap.put(vehicle, serviceMap);
            }
        }

        return vehicleMap;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Counts how many times each service type appears in the records.
    */
    public HashMap<String, Integer> getServiceCount() {
        HashMap<String, Integer> serviceMap = new HashMap<>();

        for (VehicleMaintenanceRecord record : data) {
            String service = record.getServiceType();
            if (serviceMap.containsKey(service)) {
                serviceMap.put(service, serviceMap.get(service) + 1);
            } else {
                serviceMap.put(service, 1);
            }
        }
        return serviceMap;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Converts service counts into percentage distribution by service type.
    */
    public HashMap<String, Double> getServiceTypeDistribution() {
        HashMap<String, Integer> map = getServiceCount();

        int total = 0;
        for (Integer frequency : map.values()) {
            total += frequency;
        }

        HashMap<String, Double> serviceMap = new HashMap<>();
        if (total == 0) {
            return serviceMap;
        }
        for (String service : map.keySet()) {
            int value = map.get(service);
            serviceMap.put(service, (value * 100.0) / total);
        }

        return serviceMap;
    }

    // Upcoming Services Alert:
    // returns records whose nextServiceDue is from today up to `daysAhead` days.
    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns records due between today and the provided number of days ahead.
    */
    public List<VehicleMaintenanceRecord> getUpcomingServicesAlert(int daysAhead) {
        List<VehicleMaintenanceRecord> upcoming = new ArrayList<>();
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusDays(daysAhead);

        for (VehicleMaintenanceRecord record : data) {
            LocalDate dueDate = record.getNextServiceDue();
            if ((dueDate.isEqual(today) || dueDate.isAfter(today)) &&
                    (dueDate.isEqual(endDate) || dueDate.isBefore(endDate))) {
                upcoming.add(record);
            }
        }

        return upcoming;
    }

    /*
        Name: Karim Eldagwi
        Classname: CEN-3024C
        Date: March 9, 2026

        Explain: Returns records due in the default next 7 days window.
    */
    public List<VehicleMaintenanceRecord> getUpcomingServicesAlert() {
        return getUpcomingServicesAlert(7);
    }

}
