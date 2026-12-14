
package main;

class Animal3 {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog3 extends Animal3 {
    void sound() {
        System.out.println("Bark");
    }
}

class Cat3 extends Animal3 {
    void sound() {
        System.out.println("Meow");
    }
}

public class HierIn {
    public static void main(String[] args) {
        Dog3 d = new Dog3();
        Cat3 c = new Cat3();

        d.sound();
        c.sound();
    }
}
