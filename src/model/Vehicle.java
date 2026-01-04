package model;

public abstract class Vehicle {
    private final int id;
    private String brand;
    private String model;
    private double baseRate;
    private VehicleStatus status;
    
    public Vehicle(int id, String brand, String model, double baseRate) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.baseRate = baseRate;
        this.status = VehicleStatus.AVAILABLE;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }  

    public String getModel() {
        return model;
    }

    public double getBaseRate() {
        return baseRate;
    }
    
    public VehicleStatus getStatus() {
        return status;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setBaseRate(double baseRate) {
        this.baseRate = baseRate;
    }

    public void markAsAvailable() {
        this.status = VehicleStatus.AVAILABLE;
    }

    public void markAsRented() {
        this.status = VehicleStatus.RENTED;
    }

    public void markAsMaintenance() {
        this.status = VehicleStatus.MAINTENANCE;
    }

    public abstract double calculateRent(int days);

    public String toString() {
        return getClass().getSimpleName() + " [id=" + id + ", brand=" + brand + ", model=" + model + ", baseRate=" + baseRate
                + ", status=" + status + "]";
    }
}
