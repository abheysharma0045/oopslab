abstract class Shape {
    abstract double area();
    abstract double perimeter();

    boolean compareArea(Shape other) {
        return Math.abs(area() - other.area()) < 0.000001;
    }

    boolean compareArea(double numericArea) {
        return Math.abs(area() - numericArea) < 0.000001;
    }
}

class Circle extends Shape {
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    Circle() {
        this(1.0);
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    private double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    Rectangle(double side) {
        this(side, side);
    }

    @Override
    double area() {
        return length * width;
    }

    @Override
    double perimeter() {
        return 2 * (length + width);
    }
}

class Triangle extends Shape {
    private double a, b, c;

    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    double area() {
        double s = (a + b + c) / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    double perimeter() {
        return a + b + c;
    }
}

public class ShapeHierarchyAreaSorting {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(3),
            new Rectangle(4, 6),
            new Triangle(3, 4, 5),
            new Rectangle(5)
        };

        // Sort in descending order by area (simple bubble sort).
        for (int i = 0; i < shapes.length - 1; i++) {
            for (int j = 0; j < shapes.length - 1 - i; j++) {
                if (shapes[j].area() < shapes[j + 1].area()) {
                    Shape temp = shapes[j];
                    shapes[j] = shapes[j + 1];
                    shapes[j + 1] = temp;
                }
            }
        }

        System.out.println("Shapes in descending order of area:");
        for (Shape shape : shapes) {
            System.out.printf("%s: Area = %.2f, Perimeter = %.2f%n",
                    shape.getClass().getSimpleName(),
                    shape.area(), shape.perimeter());
        }

        System.out.println("First two shapes have equal area: "
                + shapes[0].compareArea(shapes[1]));
        System.out.println("Largest shape has area 50: "
                + shapes[0].compareArea(50.0));
    }
}
