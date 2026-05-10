// 1. Base Class (Parent)
class Employee {
    // ENCAPSULATION: Private fields
    private String name;
    private int id;
    private double baseSalary;

    public Employee(String name, int id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    // ENCAPSULATION: Public Getters and Setters
    public String getName() { return name; }
    public double getBaseSalary() { return baseSalary; }

    // This method will be inherited
    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name);
    }
    
    // To be overridden by children
    public double calculateNetSalary() {
        return baseSalary;
    }
}

// 2. INHERITANCE: FullTimeEmployee gets a bonus
class FullTimeEmployee extends Employee {
    private double bonus;

    public FullTimeEmployee(String name, int id, double baseSalary, double bonus) {
        super(name, id, baseSalary); // Using parent constructor
        this.bonus = bonus;
    }

    @Override
    public double calculateNetSalary() {
        return getBaseSalary() + bonus; 
    }
}

// 2. INHERITANCE: ContractEmployee gets hourly pay (baseSalary acts as hourly rate here)
class ContractEmployee extends Employee {
    private int hoursWorked;

    public ContractEmployee(String name, int id, double hourlyRate, int hoursWorked) {
        super(name, id, hourlyRate);
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateNetSalary() {
        return getBaseSalary() * hoursWorked;
    }
}

// 3. Execution
public class PayrollApp {
    public static void main(String[] args) {
        // Creating objects
        FullTimeEmployee ft = new FullTimeEmployee("John Doe", 101, 3000, 500);
        ContractEmployee ct = new ContractEmployee("Jane Smith", 102, 50, 160);

        // Displaying results
        System.out.println("--- Payroll Records ---");
        
        ft.displayInfo();
        System.out.println("Total Pay: $" + ft.calculateNetSalary());

        System.out.println("-----------------------");

        ct.displayInfo();
        System.out.println("Total Pay: $" + ct.calculateNetSalary());
    }
}
