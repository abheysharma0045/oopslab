public class GenericMaximum {
    public static <T extends Comparable<T>> T findMaximum(T a, T b, T c) {
        T maximum = a;
        if (b.compareTo(maximum) > 0) maximum = b;
        if (c.compareTo(maximum) > 0) maximum = c;
        return maximum;
    }

    public static void main(String[] args) {
        System.out.println("Maximum Integer: " + findMaximum(12, 45, 30));
        System.out.println("Maximum Double: " + findMaximum(4.5, 9.2, 7.8));
        System.out.println("Maximum String: " + findMaximum("Apple", "Mango", "Banana"));
    }
}
