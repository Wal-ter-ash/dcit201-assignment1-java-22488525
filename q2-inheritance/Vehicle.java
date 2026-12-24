// Name: Walter Oliver Quarshie
// Student ID: 22488525 
// Question 2: Inheritance

public class Vehicle {
    public static final double RATE_PER_KM = 1.50;

    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    // Constructor
    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    // Getter for registration number 
    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    // Getter for capacity
    public int getCapacity() {
        return capacity;
    }

    // Calculate  vehicle fare
    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    // Return vehicle details
    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}
