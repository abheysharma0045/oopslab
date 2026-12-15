class Box<T> {
    private T value;

    void setValue(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}

public class GenericBox {
    public static void main(String[] args) {
        Box<Integer> integerBox = new Box<>();
        Box<String> stringBox = new Box<>();
        Box<Double> doubleBox = new Box<>();

        integerBox.setValue(100);
        stringBox.setValue("Java Generics");
        doubleBox.setValue(45.75);

        System.out.println("Integer stored: " + integerBox.getValue());
        System.out.println("String stored: " + stringBox.getValue());
        System.out.println("Double stored: " + doubleBox.getValue());
    }
}
