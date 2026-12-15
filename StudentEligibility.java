class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

class Student {
    private String name;
    private int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void checkEligibility() throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }
        System.out.println("Student is Eligible");
    }

    String getName() {
        return name;
    }
}

public class StudentEligibility {
    public static void main(String[] args) {
        Student student = new Student("Rahul", 17);

        System.out.println("Student Name: " + student.getName());
        try {
            student.checkEligibility();
        } catch (InvalidAgeException e) {
            System.out.println("Eligibility Error: " + e.getMessage());
        }
    }
}
