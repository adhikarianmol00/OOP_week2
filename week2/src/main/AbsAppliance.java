
package main;

abstract class Appliance8 {
    void turnOn() {
        System.out.println("Appliance turned on.");
    }

    abstract void operate();
}

class WashingMachine8 extends Appliance8 {
    void operate() {
        System.out.println("Washing clothes.");
    }
}

public class AbsAppliance {
    public static void main(String[] args) {
        WashingMachine8 w = new WashingMachine8();

        w.turnOn();
        w.operate();
    }
}
