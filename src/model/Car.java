package model;

public class Car extends Vehicle {
    private final double comfortCharge;

    public Car(int id, String brand, String model, double baseRate, double comfortCharge) {
        super(id, brand, model, baseRate);
        this.comfortCharge = comfortCharge;
    }

    @Override
    public double calculateRent(int days) {
        if(days <= 0) return 0.0;
        return (getBaseRate() * days) + comfortCharge;
    }

    @Override
    public String toString() {
        return super.toString() + " [comfortCharge=" + comfortCharge + "]";
    }
}
