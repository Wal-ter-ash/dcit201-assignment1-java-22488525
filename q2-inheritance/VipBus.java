// Name: Walter Oliver Quarshie
// Student ID: 22488525
// Question 2: Inheritance

public class VipBus extends IntercityBus {
    private boolean hasWifi;

    // Constructor
    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    // Calculate fare for VIP Bus
    @Override
    public double calculateFare(double km) {
        return 1.5 * super.calculateFare(km);
    }

    // Return VIP Bus details
    @Override
    public String getDetails() {
        return super.getDetails() + " | WiFi: " + (hasWifi ? "Available" : "Not Available");
    } 
}
