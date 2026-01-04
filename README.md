# Vehicle-Rental-System
A Java-based console application designed with a strong object-oriented architecture to simulate real-world vehicle rental operations. The project emphasizes clean OOP principles, abstraction, inheritance, polymorphism, and encapsulation through modular domain modeling and scalable design


This is a console-based Vehicle Rental System implemented in Java using core Object-Oriented Programming (OOP) principles. The application simulates real-world vehicle rental operations such as adding vehicles, renting vehicles, returning vehicles, and tracking active rentals.

The project focuses on clean design, proper separation of concerns, and correct usage of OOP concepts.

OOP CONCEPTS USED

Abstraction: Vehicle is an abstract base class
Inheritance: Car, Bike, and Truck extend Vehicle
Polymorphism: Different rent calculation logic for each vehicle type
Encapsulation: Private fields with controlled access

PROJECT STRUCTURE

src
│
├── app
│ └── App.java (Main class – user interaction)
│
└── model
├── Vehicle.java (Abstract base class)
├── Car.java
├── Bike.java
├── Truck.java
├── VehicleStatus.java (Enum for availability state)
├── Customer.java
├── Rental.java
└── RentalService.java (Business logic layer)

FEATURES

Add vehicles to the system (in-memory)
View available vehicles
Rent a vehicle using vehicle ID
Return a rented vehicle
View active rentals
Prevent renting unavailable vehicles

TECHNOLOGIES USED
Java, Java Collections Framework (HashMap, ArrayList), java.time.LocalDate, Console input/output

HOW THE SYSTEM WORKS

Vehicles are added at program startup.
A menu-driven interface allows the user to perform actions.
All rental logic is handled by the RentalService class.
The main class only handles user input and output.

DESIGN HIGHLIGHTS
HashMap used for O(1) vehicle lookup by ID
Service layer acts as the single source of truth
No business logic inside the main method
Clean and extensible architecture

POSSIBLE FUTURE ENHANCEMENTS
Input validation and custom exceptions, Persistent storage (database or file), Graphical or web-based interface, User authentication
