
package main;

class Vehicle6 {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Car6 extends Vehicle6 {
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}

public class SuperMet {
    public static void main(String[] args) {
        Car6 c = new Car6();
        c.start();
    }
}
