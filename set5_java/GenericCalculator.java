class Calculator<T extends Number> {
    private T first;
    private T second;

    Calculator(T first, T second) {
        this.first = first;
        this.second = second;
    }

    void calculate() {
        double a = first.doubleValue();
        double b = second.doubleValue();

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));

        if (b == 0.0) {
            System.out.println("Division: Cannot divide by zero.");
        } else {
            System.out.println("Division: " + (a / b));
        }
    }
}

public class GenericCalculator {
    public static void main(String[] args) {
        System.out.println("Integer values (20, 5):");
        Calculator<Integer> integerCalculator = new Calculator<>(20, 5);
        integerCalculator.calculate();

        System.out.println("\nDouble values (12.5, 2.5):");
        Calculator<Double> doubleCalculator = new Calculator<>(12.5, 2.5);
        doubleCalculator.calculate();

        System.out.println("\nDivision by zero example:");
        Calculator<Double> zeroCalculator = new Calculator<>(10.0, 0.0);
        zeroCalculator.calculate();
    }
}
