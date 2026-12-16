import java.util.Scanner;

interface Shape {
    double calculateArea();
}

class Square implements Shape {
    private double side;

    Square(double side) {
        this.side = side;
    }

    public double calculateArea() {
        return side * side;
    }
}

class Circle implements Shape {
    private double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle implements Shape {
    private double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public double calculateArea() {
        return length * breadth;
    }
}

public class ShapeAreaDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter square side: ");
        double side = sc.nextDouble();

        System.out.print("Enter circle radius: ");
        double radius = sc.nextDouble();

        System.out.print("Enter rectangle length and breadth: ");
        double length = sc.nextDouble();
        double breadth = sc.nextDouble();

        Shape square = new Square(side);
        Shape circle = new Circle(radius);
        Shape rectangle = new Rectangle(length, breadth);

        System.out.printf("Area of Square: %.2f%n", square.calculateArea());
        System.out.printf("Area of Circle: %.2f%n", circle.calculateArea());
        System.out.printf("Area of Rectangle: %.2f%n", rectangle.calculateArea());

        sc.close();
    }
}
