class Box<T> {
    private T value;

    Box(T value) {
        this.value = value;
    }

    void setValue(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}

public class GenericStorage {
    public static void main(String[] args) {
        Box<Integer> integerBox = new Box<>(100);
        Box<String> stringBox = new Box<>("Hello Java");
        Box<Double> doubleBox = new Box<>(25.75);

        System.out.println("Integer value: " + integerBox.getValue());
        System.out.println("String value: " + stringBox.getValue());
        System.out.println("Double value: " + doubleBox.getValue());

        stringBox.setValue("Generics are useful");
        System.out.println("Updated string: " + stringBox.getValue());
    }
}
