package main;


class Person2 {
    void displayInfo() {
        System.out.println("Person Information");
    }
}

class Employee2 extends Person2 {
    void displayRole() {
        System.out.println("Employee");
    }
}

class Manager2 extends Employee2 {
    void displayDepartment() {
        System.out.println("Management Department");
    }
}

public class MultiIn {
    public static void main(String[] args) {
        Manager2 m = new Manager2();

        m.displayInfo();
        m.displayRole();
        m.displayDepartment();
    }
}
