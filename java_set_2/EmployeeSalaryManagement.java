class Employee {
    private int employeeId;
    private String name;
    private double basicSalary;

    public Employee(int id, String name, double basicSalary) {
        this.employeeId = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public double calculateHRA() {
        return basicSalary * 0.20;
    }

    public double calculateDA() {
        return basicSalary * 0.10;
    }

    public double calculateBonus() {
        return basicSalary > 50000 ? basicSalary * 0.05 : 0;
    }

    public double calculateGrossSalary() {
        return basicSalary + calculateHRA() + calculateDA() + calculateBonus();
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.printf("Basic Salary: %.2f%n", basicSalary);
        System.out.printf("HRA: %.2f%n", calculateHRA());
        System.out.printf("DA: %.2f%n", calculateDA());
        System.out.printf("Bonus: %.2f%n", calculateBonus());
        System.out.printf("Gross Salary: %.2f%n", calculateGrossSalary());
    }

    public static Employee higherPaid(Employee first, Employee second) {
        return first.calculateGrossSalary() >= second.calculateGrossSalary() ? first : second;
    }
}

public class EmployeeSalaryManagement {
    public static void main(String[] args) {
        Employee e1 = new Employee(1, "Aamir", 45000);
        Employee e2 = new Employee(2, "Sara", 60000);
        Employee e3 = new Employee(3, "Rahul", 52000);

        Employee[] employees = {e1, e2, e3};
        for (Employee e : employees) {
            e.displayDetails();
            System.out.println();
        }

        Employee higher = Employee.higherPaid(e1, e2);
        System.out.println("Higher gross salary is earned by:");
        higher.displayDetails();
    }
}
