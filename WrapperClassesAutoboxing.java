import java.util.ArrayList;

public class WrapperClassesAutoboxing {
    public static void main(String[] args) {
        int number = 25;
        Integer wrapped = number;       // Autoboxing
        int unwrapped = wrapped;        // Unboxing

        System.out.println("Original int: " + number);
        System.out.println("Integer object: " + wrapped);
        System.out.println("Unboxed int: " + unwrapped);

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        int sum = 0;
        for (int value : numbers) sum += value;
        double average = (double) sum / numbers.size();

        System.out.println("Numbers: " + numbers);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

        int parsedInt = Integer.parseInt("123");
        double parsedDouble = Double.parseDouble("45.67");
        String convertedString = Integer.toString(789);

        System.out.println("Integer.parseInt: " + parsedInt);
        System.out.println("Double.parseDouble: " + parsedDouble);
        System.out.println("Integer.toString: " + convertedString);
    }
}
