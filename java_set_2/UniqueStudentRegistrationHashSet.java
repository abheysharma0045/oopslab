import java.util.HashSet;
import java.util.Objects;

class Student {
    private int registrationNumber;
    private String name;

    public Student(int registrationNumber, String name) {
        this.registrationNumber = registrationNumber;
        this.name = name;
    }

    public int getRegistrationNumber() {
        return registrationNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;
        Student other = (Student) obj;
        return registrationNumber == other.registrationNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(registrationNumber);
    }

    public void display() {
        System.out.println("Registration Number: " + registrationNumber
                + ", Name: " + name);
    }
}

public class UniqueStudentRegistrationHashSet {
    public static void main(String[] args) {
        HashSet<Student> students = new HashSet<>();

        Student s1 = new Student(101, "Aamir");
        Student s2 = new Student(101, "Aamir Khan");
        Student s3 = new Student(102, "Sara");

        System.out.println("Add first student: " + students.add(s1));
        System.out.println("Add duplicate registration: " + students.add(s2));
        System.out.println("Add another student: " + students.add(s3));

        System.out.println("\\nRegistered Students:");
        for (Student student : students) student.display();

        System.out.println("\\nIs registration 101 present?");
        boolean registered = false;
        for (Student student : students) {
            if (student.getRegistrationNumber() == 101) {
                registered = true;
                break;
            }
        }
        System.out.println(registered ? "Yes" : "No");
    }
}
