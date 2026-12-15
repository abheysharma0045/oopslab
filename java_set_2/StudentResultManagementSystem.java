import java.util.Scanner;

class Student {
    private int rollNumber;
    private String name;
    private int mark1, mark2, mark3;

    public Student(int rollNumber, String name, int mark1, int mark2, int mark3) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    public int getRollNumber() { return rollNumber; }
    public String getName() { return name; }
    public int getMark1() { return mark1; }
    public int getMark2() { return mark2; }
    public int getMark3() { return mark3; }

    public int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    public double calculatePercentage() {
        return calculateTotal() / 3.0;
    }

    public String calculateGrade() {
        double percentage = calculatePercentage();
        if (percentage >= 90) return "A";
        if (percentage >= 75) return "B";
        if (percentage >= 60) return "C";
        return "D";
    }

    public void displayDetails() {
        System.out.println("Roll Number: " + getRollNumber());
        System.out.println("Name: " + getName());
        System.out.println("Total Marks: " + calculateTotal() + " / 300");
        System.out.printf("Percentage: %.1f%%%n", calculatePercentage());
        System.out.println("Grade: " + calculateGrade());
    }
}

public class StudentResultManagementSystem {
    public static void main(String[] args) {
        Student student = new Student(101, "Aamir", 85, 90, 80);
        student.displayDetails();
    }
}
