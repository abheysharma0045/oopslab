interface Drawable {
    void draw();
}

abstract class Shape {
    abstract double calculateArea();

    void display() {
        System.out.printf("Area: %.2f%n", calculateArea());
    }
}

class Circle extends Shape implements Drawable {
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }

    public void draw() {
        System.out.println("Drawing a Circle.");
    }
}

class Rectangle extends Shape implements Drawable {
    private double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double calculateArea() {
        return length * width;
    }

    public void draw() {
        System.out.println("Drawing a Rectangle.");
    }
}

public class ShapeCalculation {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(5), new Rectangle(4, 6) };
        Drawable[] drawings = { (Drawable) shapes[0], (Drawable) shapes[1] };

        for (int i = 0; i < shapes.length; i++) {
            drawings[i].draw();
            shapes[i].display();
            System.out.println();
        }
    }
}
