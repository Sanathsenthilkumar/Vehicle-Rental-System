package model;

public class Bike extends Vehicle {

    public Bike(int id, String brand, String model, double baseRate) {
        super(id, brand, model, baseRate);
    }

    @Override
    public double calculateRent(int days) {
        if(days <= 0) return 0.0;
        return (getBaseRate() * days);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}