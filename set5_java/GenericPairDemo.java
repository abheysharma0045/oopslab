class Pair<K, V> {
    private K key;
    private V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    K getKey() {
        return key;
    }

    V getValue() {
        return value;
    }
}

public class GenericPairDemo {
    public static void main(String[] args) {
        Pair<Integer, String> student = new Pair<>(101, "Aman Sharma");
        Pair<Integer, Double> employee = new Pair<>(5001, 55000.50);

        System.out.println("Student Information:");
        System.out.println("Roll Number: " + student.getKey());
        System.out.println("Name: " + student.getValue());

        System.out.println("\nEmployee Information:");
        System.out.println("Employee ID: " + employee.getKey());
        System.out.println("Salary: Rs. " + employee.getValue());
    }
}
