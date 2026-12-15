class Calculator {
    int calculate(int a, int b) {
        System.out.println("int, int overload");
        return a + b;
    }

    double calculate(double a, double b) {
        System.out.println("double, double overload");
        return a + b;
    }

    long calculate(long a, long b) {
        System.out.println("long, long overload");
        return a + b;
    }

    double calculate(int a, double b) {
        System.out.println("int, double overload");
        return a + b;
    }
}

public class MethodOverloadingTypePromotion {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println("int + int = " + c.calculate(10, 20));
        System.out.println("long + long = " + c.calculate(10L, 20L));
        System.out.println("float + float = " + c.calculate(10.5f, 20.5f));
        System.out.println("double + double = " + c.calculate(10.5, 20.5));

        // calculate(10, 20L) is ambiguous between (long, long) and (int, double).
        // Uncommenting the next line causes a compile-time ambiguity error.
        // System.out.println(c.calculate(10, 20L));

        // Explicit casts resolve the ambiguity:
        System.out.println("int, long (cast) = " + c.calculate(10, (double) 20L));
        System.out.println("int, float = " + c.calculate(10, 20.5f));

        // The call calculate(10, 20) selects calculate(int, int).
        // Equally applicable overloads can make a call ambiguous at compile time.
    }
}
