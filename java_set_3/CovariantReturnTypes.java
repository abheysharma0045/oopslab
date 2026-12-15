class Animal {
    Animal reproduce() {
        System.out.println("Animal reproduces");
        return new Animal();
    }

    void sound(String type) {
        System.out.println("Animal sound: " + type);
    }
}

class Dog extends Animal {
    @Override
    Dog reproduce() {
        System.out.println("Dog reproduces");
        return new Dog();
    }

    void sound(int times) {
        for (int i = 0; i < times; i++) {
            System.out.println("Woof!");
        }
    }
}

public class CovariantReturnTypes {
    public static void main(String[] args) {
        Animal animal = new Dog();
        Animal result1 = animal.reproduce();

        Dog dog = new Dog();
        Dog result2 = dog.reproduce();

        dog.sound("bark");
        dog.sound(2);
    }
}

// Dog may return Dog when overriding Animal's reproduce() method.
// Return type alone cannot distinguish ordinary overloaded methods.
