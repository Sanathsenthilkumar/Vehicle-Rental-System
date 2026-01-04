package model;

public class Customer {
    private final int id;
    private String name;
    private String licenseNumber;

    public Customer(int id, String name, String licenseNumber) {
        this.id = id;
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String toString() {
        return "Customer [id=" + id + ", name=" + name + "]";
    }
}
