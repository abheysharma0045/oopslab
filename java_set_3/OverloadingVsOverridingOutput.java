class A {
    void show(Object x) {
        System.out.println("A-Object");
    }
}

class B extends A {
    @Override
    void show(Object x) {
        System.out.println("B-Object");
    }

    void show(String x) {
        System.out.println("B-String");
    }
}

public class OverloadingVsOverridingOutput {
    public static void main(String[] args) {
        A a = new B();

        String text = "Hello";
        Object object = text;

        a.show(text);
        a.show(object);
        a.show(null);
    }
}

// All three calls use the signature show(Object), because the reference
// type is A and A declares only show(Object). Runtime dispatch then invokes
// B's overridden show(Object), so each call prints B-Object.
