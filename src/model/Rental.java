package model;

import java.time.LocalDate;

public class Rental {
    private final int rentalId;
    private final Vehicle vehicle;
    private final Customer customer;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private double totalCost;

    public Rental(int rentalId, Vehicle vehicle, Customer customer, LocalDate startDate, LocalDate endDate) {
        this.rentalId = rentalId;
        this.vehicle = vehicle;
        this.customer = customer;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getRentalId() {
        return rentalId;
    }
    public Vehicle getVehicle() {
        return vehicle;
    }
    public Customer getCustomer() {
        return customer;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public LocalDate getEndDate() {
        return endDate;
    }
    public double getTotalCost() {
        return totalCost;
    }
    
    public int getRentalDays() {
        int days = (int) (endDate.toEpochDay() - startDate.toEpochDay());
        return Math.max(days, 0);
    }

    public void calculateTotalCost() {
        int days = getRentalDays();
        this.totalCost = vehicle.calculateRent(days);
    }

    public String toString() {
        return "Rental [rentalId=" + rentalId + ", vehicle=" + vehicle + ", customer=" + customer + ", startDate="
                + startDate + ", endDate=" + endDate + ", totalCost=" + totalCost + "]";
    }

}
