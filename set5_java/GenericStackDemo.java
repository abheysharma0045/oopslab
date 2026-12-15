import java.util.ArrayList;

class Stack<T> {
    private ArrayList<T> items = new ArrayList<>();

    void push(T value) {
        items.add(value);
        System.out.println("Pushed: " + value);
    }

    T pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Cannot pop.");
            return null;
        }
        return items.remove(items.size() - 1);
    }

    T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty. Nothing to peek.");
            return null;
        }
        return items.get(items.size() - 1);
    }

    boolean isEmpty() {
        return items.isEmpty();
    }
}

public class GenericStackDemo {
    public static void main(String[] args) {
        System.out.println("Integer Stack:");
        Stack<Integer> integerStack = new Stack<>();
        integerStack.push(10);
        integerStack.push(20);
        System.out.println("Top element: " + integerStack.peek());
        System.out.println("Popped: " + integerStack.pop());
        System.out.println("Popped: " + integerStack.pop());
        integerStack.pop();

        System.out.println("\nString Stack:");
        Stack<String> stringStack = new Stack<>();
        stringStack.push("Java");
        stringStack.push("Programming");
        System.out.println("Top element: " + stringStack.peek());
        System.out.println("Popped: " + stringStack.pop());
    }
}
