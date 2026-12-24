// Name: Walter Oliver Quarshie
// Student ID: 22488525
// Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        
        // Create an array of Vehicle objects
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Accra"),
            new Taxi("GR-5678-24", 10.00, true),
            new IntercityBus("AS-1234-25", 45, 30.00, "STC"),
            new VipBus("GT-9876-25", 30, 50.00, "VIP Jeoun", true)
        };

        // Display details and calculate fares
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicle.calculateFare(20));
            System.out.println();
        }
    }
}
