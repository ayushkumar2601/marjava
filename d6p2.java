2. Package Program for Shapes
STEP 1 → Create Folder Structure
project_folder
│
├── shapes
│   ├── Square.java
│   ├── Circle.java
│   └── Triangle.java
│
└── ShapeTest.java
File 1: Square.java
/*
SAVE THIS FILE INSIDE:
shapes/Square.java
*/

package shapes;

public class Square {

    double side;

    public Square(double side) {
        this.side = side;
    }

    public double area() {
        return side * side;
    }

    public double perimeter() {
        return 4 * side;
    }
}
File 2: Circle.java
/*
SAVE THIS FILE INSIDE:
shapes/Circle.java
*/

package shapes;

public class Circle {

    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double area() {
        return 3.14 * radius * radius;
    }

    public double perimeter() {
        return 2 * 3.14 * radius;
    }
}
File 3: Triangle.java
/*
SAVE THIS FILE INSIDE:
shapes/Triangle.java
*/

package shapes;

public class Triangle {

    double a, b, c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double perimeter() {
        return a + b + c;
    }

    public double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}
File 4: ShapeTest.java
/*
SAVE THIS FILE OUTSIDE shapes FOLDER:
ShapeTest.java

HOW TO COMPILE:
javac shapes/*.java ShapeTest.java

HOW TO RUN:
java ShapeTest
*/

import shapes.*;

public class ShapeTest {

    public static void main(String args[]) {

        Square s = new Square(4);
        Circle c = new Circle(3);
        Triangle t = new Triangle(3, 4, 5);

        System.out.println("Square Area = " + s.area());
        System.out.println("Square Perimeter = " + s.perimeter());

        System.out.println("Circle Area = " + c.area());
        System.out.println("Circle Perimeter = " + c.perimeter());

        System.out.println("Triangle Area = " + t.area());
        System.out.println("Triangle Perimeter = " + t.perimeter());
    }
}