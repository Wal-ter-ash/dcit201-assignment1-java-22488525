//Name: Walter Oliver Quarshie
//Student ID: 22488525
//Question 2: Inheritance

public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }
    
    // Getter for company
    public String getCompany() {
        return company;
    }   

    // Return IntercityBus details
    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
