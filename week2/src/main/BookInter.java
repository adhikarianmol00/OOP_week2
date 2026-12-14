
package main;

interface Readable11 {
    void read();
}

interface Writable11 {
    void write();
}

class Book11 implements Readable11, Writable11 {
    public void read() {
        System.out.println("Reading book.");
    }

    public void write() {
        System.out.println("Writing book.");
    }
}

public class BookInter {
    public static void main(String[] args) {
        Book11 b = new Book11();

        b.read();
        b.write();
    }
}
