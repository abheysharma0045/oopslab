import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    public void display() {
        System.out.printf("ID: %d, Name: %s, Department: %s, Salary: %.2f%n",
                id, name, department, salary);
    }
}

public class EmployeeDirectorySorting {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Aamir", "IT", 60000));
        employees.add(new Employee(2, "Sara", "HR", 45000));
        employees.add(new Employee(3, "Rahul", "IT", 75000));
        employees.add(new Employee(4, "Neha", "Finance", 55000));
        employees.add(new Employee(5, "Karan", "IT", 90000));

        System.out.println("Employees sorted by salary (ascending):");
        Collections.sort(employees, Comparator.comparingDouble(Employee::getSalary));
        for (Employee e : employees) e.display();

        System.out.println("\\nEmployees sorted by name:");
        Collections.sort(employees, Comparator.comparing(Employee::getName));
        for (Employee e : employees) e.display();

        String department = "IT";
        System.out.println("\\nEmployees in " + department + " department:");
        for (Employee e : employees) {
            if (e.getDepartment().equalsIgnoreCase(department)) e.display();
        }

        System.out.println("\\nTop 3 highest-paid employees:");
        employees.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
        for (int i = 0; i < Math.min(3, employees.size()); i++) {
            employees.get(i).display();
        }
    }
}
