// Name: Walter Oliver Quarshie
// Student ID: 22488525
// Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {

        // Create different employee objects
        Employee employee1 = new Employee(
            "Kwame Darlington", "EMP001", 3000);
        HourlyEmployee employee2 = new HourlyEmployee(
            "Quarshie Elkanah", "EMP002", 20, 170);
        CommissionEmployee employee3 = new CommissionEmployee(
            "Omaboe Juilet", "EMP003", 2000, 10000, 0.05);
        Intern employee4 = new Intern(
            "Ofori Bernard", "EMP004");

        // Store all employees in one Employee array
        Employee[] staff = {employee1, employee2, employee3, employee4};

        // Display employee information
        System.out.println("===== EMPLOYEE PAYROLL =====");
        for (Employee e : staff) {
            System.out.println(e);
        }

        // Display total payroll
        System.out.printf("%nTotal Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        // Demonstrate bonus calculations
        System.out.printf("%n10%% Bonus for Kwame: GHS %.2f%n",
                Payroll.calculateBonus(employee1));

        System.out.printf("15%% Bonus for Kwame: GHS %.2f%n",
                Payroll.calculateBonus(employee1, 15));

        // Describe each employee
        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}