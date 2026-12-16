import java.util.Scanner;

abstract class Shape {
    abstract double calculateArea();
    abstract void displayShape();
}

class Circle extends Shape {
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double calculateArea() {
        return Math.PI * radius * radius;
    }

    void displayShape() {
        System.out.println("Shape: Circle");
        System.out.printf("Area: %.2f%n", calculateArea());
    }
}

class Rectangle extends Shape {
    private double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double calculateArea() {
        return length * breadth;
    }

    void displayShape() {
        System.out.println("Shape: Rectangle");
        System.out.printf("Area: %.2f%n", calculateArea());
    }
}

class Triangle extends Shape {
    private double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    double calculateArea() {
        return 0.5 * base * height;
    }

    void displayShape() {
        System.out.println("Shape: Triangle");
        System.out.printf("Area: %.2f%n", calculateArea());
    }
}

public class AbstractShapeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter circle radius: ");
        Shape circle = new Circle(sc.nextDouble());

        System.out.print("Enter rectangle length and breadth: ");
        Shape rectangle = new Rectangle(sc.nextDouble(), sc.nextDouble());

        System.out.print("Enter triangle base and height: ");
        Shape triangle = new Triangle(sc.nextDouble(), sc.nextDouble());

        System.out.println("\\n--- Shape Details ---");
        circle.displayShape();
        rectangle.displayShape();
        triangle.displayShape();

        sc.close();
    }
}
