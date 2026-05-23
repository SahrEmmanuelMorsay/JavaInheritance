// Base class
class Employee {
    protected String name;
    protected int employeeId;
    protected double salary;

    // Constructor
    public Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    // Method to display employee details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Base Salary: " + salary);
    }

    // Method to calculate total salary
    public double calculateSalary() {
        return salary;
    }
}

// Subclass for Full-Time Employees
class FullTimeEmployee extends Employee {
    private double bonus;

    // Constructor
    public FullTimeEmployee(String name, int employeeId, double salary, double bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }

    // Override salary calculation
    @Override
    public double calculateSalary() {
        return salary + bonus;
    }

    // Override display method
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

// Subclass for Part-Time Employees
class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    // Constructor
    public PartTimeEmployee(String name, int employeeId,
            int hoursWorked, double hourlyRate) {
        super(name, employeeId, 0);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    // Override salary calculation
    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    // Override display method
    @Override
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

// Main class
public class EmployeeManagementSystem {
    public static void main(String[] args) {

        // Create Full-Time Employee object
        FullTimeEmployee emp1 = new FullTimeEmployee("Alice", 101, 50000, 10000);

        // Create Part-Time Employee object
        PartTimeEmployee emp2 = new PartTimeEmployee("Bob", 102, 80, 20);

        // Display details
        System.out.println("=== Full-Time Employee ===");
        emp1.displayDetails();

        System.out.println("\n=== Part-Time Employee ===");
        emp2.displayDetails();
    }
}