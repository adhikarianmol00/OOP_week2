
package main;

abstract class Shape7 {
    abstract double area();
}

class Circle7 extends Shape7 {
    double area() {
        return 3.14 * 5 * 5;
    }
}

class Rectangle7 extends Shape7 {
    double area() {
        return 10 * 5;
    }
}

public class AbsShape {
    public static void main(String[] args) {
        Circle7 c = new Circle7();
        Rectangle7 r = new Rectangle7();

        System.out.println("Circle Area: " + c.area());
        System.out.println("Rectangle Area: " + r.area());
    }
}
