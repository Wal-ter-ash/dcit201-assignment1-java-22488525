// Name: Walter Oliver Quarshie
// Student ID: 22488525
// Question 3: Polymorphism

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0); 
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

   public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hourlyRate * hoursWorked;
        } else {
            double normalPay = hourlyRate * 160;
            double overtimePay = hourlyRate * 1.5 * (hoursWorked - 160);
            return normalPay + overtimePay;
        }
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}