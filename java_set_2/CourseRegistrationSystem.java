import java.util.ArrayList;
import java.util.HashMap;

class Course {
    private String courseCode;
    private String courseName;
    private int maximumCapacity;

    public Course(String code, String name, int capacity) {
        courseCode = code;
        courseName = name;
        maximumCapacity = capacity;
    }

    public String getCourseCode() { return courseCode; }
    public String getCourseName() { return courseName; }
    public int getMaximumCapacity() { return maximumCapacity; }
}

class Student {
    private String studentId;
    private String name;

    public Student(String id, String name) {
        studentId = id;
        this.name = name;
    }

    public String getStudentId() { return studentId; }

    public void display() {
        System.out.println(studentId + " - " + name);
    }
}

class RegistrationSystem {
    private HashMap<String, Course> courses = new HashMap<>();
    private HashMap<String, ArrayList<Student>> registrations = new HashMap<>();

    public void addCourse(Course course) {
        if (courses.containsKey(course.getCourseCode())) {
            System.out.println("Course already exists.");
            return;
        }
        courses.put(course.getCourseCode(), course);
        registrations.put(course.getCourseCode(), new ArrayList<Student>());
    }

    public void registerStudent(String courseCode, Student student) {
        Course course = courses.get(courseCode);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        ArrayList<Student> enrolled = registrations.get(courseCode);
        for (Student current : enrolled) {
            if (current.getStudentId().equals(student.getStudentId())) {
                System.out.println("Student already registered in this course.");
                return;
            }
        }

        if (enrolled.size() >= course.getMaximumCapacity()) {
            System.out.println("Course is full.");
            return;
        }

        enrolled.add(student);
        System.out.println(student.getStudentId() + " registered in " + course.getCourseName());
    }

    public void displayStudents(String courseCode) {
        Course course = courses.get(courseCode);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        System.out.println("Students in " + course.getCourseName() + ":");
        for (Student student : registrations.get(courseCode)) {
            student.display();
        }
    }
}

public class CourseRegistrationSystem {
    public static void main(String[] args) {
        RegistrationSystem system = new RegistrationSystem();

        system.addCourse(new Course("CS301", "Java Programming", 2));
        system.addCourse(new Course("CS302", "Data Structures", 3));

        Student s1 = new Student("S101", "Aamir");
        Student s2 = new Student("S102", "Sara");
        Student s3 = new Student("S103", "Rahul");

        system.registerStudent("CS301", s1);
        system.registerStudent("CS301", s2);
        system.registerStudent("CS301", s1); // duplicate
        system.registerStudent("CS301", s3); // course full
        system.registerStudent("CS302", s1); // student can take another course

        System.out.println();
        system.displayStudents("CS301");
        system.displayStudents("CS302");
    }
}
