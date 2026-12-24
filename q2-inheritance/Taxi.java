// Name: Walter Oliver Quarshie
// Student ID: 22488525
// Question 2: Inheritance

public class Taxi extends Vehicle {
    private boolean airConditioned;
    
    // Constructor
    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.2; // 20% extra
        }
        return fare;
    }

    // Return Taxi details
    @Override
    public String getDetails() {
        return super.getDetails() + " | Air Conditioned: " + (airConditioned ? "Yes" : "No");
    }
}
