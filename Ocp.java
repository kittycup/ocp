abstract class Shape {
    abstract double calculateArea();
}

class Circle extends Shape {
    double radius;
    Circle(double radius) {
        this.radius = radius;
    }
    double calculateArea() {
        return 3.14 * radius * radius;
    }
}

class Square extends Shape {
    double side;
    Square(double side) {
        this.side = side;
    }
    double calculateArea() {
        return side * side;
    }
}

class Triangle extends Shape {
    double base, height;
    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    double calculateArea() {
        return 0.5 * base * height;
    }
}

public class OCPDemo {
    public static void main(String[] args) {
        Shape c = new Circle(5);
        Shape s = new Square(4);
        Shape t = new Triangle(6, 3);

        System.out.println("Circle area: " + c.calculateArea());
        System.out.println("Square area: " + s.calculateArea());
        System.out.println("Triangle area: " + t.calculateArea());
    }
}
