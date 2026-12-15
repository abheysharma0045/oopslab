abstract class Employee {
    protected String name;
    protected int employeeId;

    Employee(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
    }
}

class PermanentEmployee extends Employee {
    private double basicSalary, hra, da;

    PermanentEmployee(String name, int id, double basicSalary, double hra, double da) {
        super(name, id);
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
    }

    @Override
    double calculateSalary() {
        return basicSalary + hra + da;
    }
}

class ContractEmployee extends Employee {
    private double hoursWorked, hourlyRate;

    ContractEmployee(String name, int id, double hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

public class EmployeeSalaryManagement {
    public static void main(String[] args) {
        Employee permanent = new PermanentEmployee("Aman", 101, 30000, 8000, 4000);
        Employee contract = new ContractEmployee("Riya", 102, 120, 250);

        permanent.displayDetails();
        System.out.printf("Calculated Salary: %.2f%n%n", permanent.calculateSalary());

        contract.displayDetails();
        System.out.printf("Calculated Salary: %.2f%n", contract.calculateSalary());
    }
}
