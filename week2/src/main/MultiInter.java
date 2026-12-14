
package main;

interface Swimable10 {
    void swim();
}

interface Flyable10 {
    void fly();
}

class Duck10 implements Swimable10, Flyable10 {
    public void swim() {
        System.out.println("Duck is swimming.");
    }

    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class MultiInter {
    public static void main(String[] args) {
        Duck10 d = new Duck10();

        d.swim();
        d.fly();
    }
}
