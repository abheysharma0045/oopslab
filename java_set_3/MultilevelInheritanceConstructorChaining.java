class Person {
    protected String name;
    protected int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person constructor called");
    }
}

class Employee extends Person {
    protected int employeeId;
    protected double salary;

    Employee(String name, int age, int employeeId, double salary) {
        super(name, age);
        this.employeeId = employeeId;
        this.salary = salary;
        System.out.println("Employee constructor called");
    }
}

class Developer extends Employee {
    private String programmingLanguage;
    private String projectName;

    Developer(String name, int age, int employeeId, double salary,
              String language, String project) {
        super(name, age, employeeId, salary);
        programmingLanguage = language;
        projectName = project;
        System.out.println("Developer constructor called");
    }

    void display() {
        System.out.println("\\nDeveloper Details");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Programming Language: " + programmingLanguage);
        System.out.println("Project: " + projectName);
    }
}

public class MultilevelInheritanceConstructorChaining {
    public static void main(String[] args) {
        Developer d = new Developer("Aamir", 24, 501, 60000,
                                    "Java", "Student Portal");
        d.display();
    }
}

// Challenge: super() must be the first statement in a constructor.
// If omitted, Java inserts super() automatically when possible.
