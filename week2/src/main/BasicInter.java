
package main;

interface Runnable9 {
    void run();
}

class Car9 implements Runnable9 {
    public void run() {
        System.out.println("Car is running.");
    }
}

public class BasicInter {
    public static void main(String[] args) {
        Car9 c = new Car9();
        c.run();
    }
}
