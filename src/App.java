
import java.time.LocalDate;
import java.util.*;
import model.Bike;
import model.Car;
import model.Customer;
import model.Rental;
import model.RentalService;
import model.Truck;
import model.Vehicle;

public class App {

    public static void main(String[] args) throws Exception {

        RentalService rentalService = new RentalService();

        Car car1 = new Car(1, "Toyota", "Corolla 2020", 5000.0, 500.0);
        Car car2 = new Car(2, "Honda", "Civic 2019", 4500.0, 450.0);
        Bike bike1 = new Bike(3, "Yamaha", "2018", 3000.0);
        Bike bike2 = new Bike(4, "Kawasaki", "Ninja 2021", 4000.0);
        Truck truck1 = new Truck(5, "Ford", "F-150 2017", 8000.0, 2000.0);

        rentalService.addVehicle(car1);
        rentalService.addVehicle(car2);
        rentalService.addVehicle(bike1);
        rentalService.addVehicle(bike2);
        rentalService.addVehicle(truck1);

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. View Available Vehicles");
            System.out.println("2. Rent a Vehicle");
            System.out.println("3. Return a Vehicle");
            System.out.println("4. View Active Rentals");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Available Vehicles:");
                Map<Integer, Vehicle> availableVehicles = rentalService.getAvailableVehicles();
                System.out.print(availableVehicles);
            } else if (choice == 2) {
                System.out.print("Enter Vehicle ID to rent: ");
                int vehicleId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Customer Name: ");
                String name = sc.nextLine();

                System.out.print("Enter License Number: ");
                String license = sc.nextLine();

                System.out.print("Enter Start Date (YYYY-MM-DD): ");
                LocalDate startDate = LocalDate.parse(sc.next());

                System.out.print("Enter End Date (YYYY-MM-DD): ");
                LocalDate endDate = LocalDate.parse(sc.next());

                Customer customer = new Customer(1, name, license);

                boolean success = rentalService.rentVehicle(vehicleId, customer, startDate, endDate);

                if (success) {
                    System.out.println("Vehicle rented successfully.");
                } else {
                    System.out.println("Vehicle could not be rented.");
                }
            } else if (choice == 3) {
                List<Rental> activeRentals = rentalService.getActiveRentals();

                if (activeRentals.isEmpty()) {
                    System.out.println("No active rentals.");
                    continue;
                }

                System.out.println("Active Rentals:");
                for (int i = 0; i < activeRentals.size(); i++) {
                    System.out.println((i + 1) + ". " + activeRentals.get(i));
                }

                System.out.print("Select rental to return: ");
                int rentalChoice = sc.nextInt();

                if (rentalChoice < 1 || rentalChoice > activeRentals.size()) {
                    System.out.println("Invalid selection.");
                    continue;
                }

                Rental rentalToReturn = activeRentals.get(rentalChoice - 1);

                boolean success = rentalService.returnVehicle(rentalToReturn);

                if (success) {
                    System.out.println("Vehicle returned successfully.");
                } else {
                    System.out.println("Failed to return vehicle.");
                }
            } else if (choice == 4) {
                List<Rental> activeRentals = rentalService.getActiveRentals();
                for (Rental rental : activeRentals) {
                    System.out.println(rental);
                }
            } else if (choice == 5) {
                System.out.println("Exiting...");
                break;
            }
        }

    }
}
