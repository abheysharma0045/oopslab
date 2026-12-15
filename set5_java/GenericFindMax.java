public class GenericFindMax {
    public static <T extends Comparable<T>> T findMax(T a, T b, T c) {
        T maximum = a;

        if (b.compareTo(maximum) > 0) {
            maximum = b;
        }
        if (c.compareTo(maximum) > 0) {
            maximum = c;
        }
        return maximum;
    }

    public static void main(String[] args) {
        System.out.println("Maximum Integer: " + findMax(15, 42, 27));
        System.out.println("Maximum Double: " + findMax(8.5, 3.2, 9.7));
        System.out.println("Maximum String: " + findMax("Apple", "Mango", "Banana"));
    }
}
