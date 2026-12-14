
package main;

interface A12 {
    default void show() {
        System.out.println("Interface A");
    }
}

interface B12 {
    default void show() {
        System.out.println("Interface B");
    }
}

class C12 implements A12, B12 {
    public void show() {
        A12.super.show();
        B12.super.show();
    }
}

public class DefaultCon {
    public static void main(String[] args) {
        C12 c = new C12();
        c.show();
    }
}
