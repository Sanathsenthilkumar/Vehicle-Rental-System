package model;

public class Truck extends Vehicle {
    private final double loadCharge;

    public Truck(int id, String brand, String model, double baseRate, double loadCharge) {
        super(id, brand, model, baseRate);
        this.loadCharge = loadCharge;
    }

    @Override
    public double calculateRent(int days) {
        if(days <= 0) return 0.0;
        return (getBaseRate() * days) + loadCharge;
    }

    @Override
    public String toString() {
        return super.toString() + " [loadCharge=" + loadCharge + "]";
    }
}
