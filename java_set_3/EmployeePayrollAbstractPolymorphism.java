abstract class Employee {
    protected int employeeId;
    protected String name;

    Employee(int id, String name) {
        employeeId = id;
        this.name = name;
    }

    abstract double calculateSalary();

    void printPayroll() {
        System.out.printf("%d  %-12s Salary: %.2f%n",
                employeeId, name, calculateSalary());
    }
}

class PermanentEmployee extends Employee {
    private double monthlySalary;
    private double allowance;

    PermanentEmployee(int id, String name, double salary, double allowance) {
        super(id, name);
        monthlySalary = salary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return monthlySalary + allowance;
    }

    double calculateSalary(double bonus) {
        return calculateSalary() + bonus;
    }
}

class ContractEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    ContractEmployee(int id, String name, int hours, double rate) {
        super(id, name);
        hoursWorked = hours;
        hourlyRate = rate;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

class CommissionEmployee extends Employee {
    private double sales;
    private double commissionRate;

    CommissionEmployee(int id, String name, double sales, double rate) {
        super(id, name);
        this.sales = sales;
        commissionRate = rate;
    }

    @Override
    double calculateSalary() {
        return sales * commissionRate / 100.0;
    }
}

public class EmployeePayrollAbstractPolymorphism {
    public static void main(String[] args) {
        Employee[] employees = {
            new PermanentEmployee(1, "Aamir", 40000, 5000),
            new ContractEmployee(2, "Sara", 160, 300),
            new CommissionEmployee(3, "Rahul", 200000, 8)
        };

        System.out.println("Payroll Report");
        for (Employee employee : employees) {
            employee.printPayroll();
        }

        PermanentEmployee permanent =
                (PermanentEmployee) employees[0];
        System.out.println("Permanent salary with bonus: "
                + permanent.calculateSalary(3000));
    }
}

// An abstract class cannot be instantiated, but an Employee reference
// can refer to a concrete subclass object and call its overridden method.
