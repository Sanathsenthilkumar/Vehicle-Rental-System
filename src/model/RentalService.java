package model;

import java.time.LocalDate;
import java.util.*;

public class RentalService {

    private HashMap<Integer, Vehicle> vehicles;
    private ArrayList<Rental> rentals;

    public RentalService() {
        this.vehicles = new HashMap<>();
        this.rentals = new ArrayList<>();
    }

    public boolean addVehicle(Vehicle vehicle) {
        if (vehicles.containsKey(vehicle.getId())) {
            return false;
        }
        vehicles.put(vehicle.getId(), vehicle);
        return true;
    }

    public HashMap<Integer, Vehicle> getAvailableVehicles() {
        HashMap<Integer, Vehicle> availableVehicles = new HashMap<>();
        for (Vehicle v : vehicles.values()) {
            if (v.getStatus() == VehicleStatus.AVAILABLE) {
                availableVehicles.put(v.getId(), v);
            }
        }
        return availableVehicles;
    }

    public boolean rentVehicle(int vehicleId, Customer customer, LocalDate startDate, LocalDate endDate) {
        Vehicle vehicle = vehicles.get(vehicleId);
        if (vehicle == null || vehicle.getStatus() != VehicleStatus.AVAILABLE) {
            return false;
        }
        Rental rental = new Rental(rentals.size() + 1, vehicle, customer, startDate, endDate);
        rental.calculateTotalCost();
        vehicle.markAsRented();
        rentals.add(rental);
        return true;
    }

    public boolean returnVehicle(Rental rental) {
        if (!rentals.contains(rental)) {
            return false;
        }
        Vehicle vehicle = rental.getVehicle();
        vehicle.markAsAvailable();
        return true;
    }

    public ArrayList<Rental> getActiveRentals() {
        ArrayList<Rental> activeRentals = new ArrayList<>();
        for (Rental r : rentals) {
            if (r.getEndDate().isAfter(LocalDate.now())) {
                activeRentals.add(r);
            }
        }
        return activeRentals;
    }
}
