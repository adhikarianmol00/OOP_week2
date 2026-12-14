package main;



class Vehicle1 {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Car1 extends Vehicle1 {
    void start() {
        System.out.println("Car started.");
    }
}

public class SingleIn {
    public static void main(String[] args) {
        Car1 c = new Car1();
        c.start();
    }
}
