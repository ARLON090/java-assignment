package week4;
class SmartDevice {
    String brand;
    String model;

    public SmartDevice(String b, String m) {
        this.brand = b;
        this.model = m;
    }

    public void turnOn() {
        System.out.println("turning on");
    }

    public void turnOff() {
        System.out.println("turning off");
    }
}

class SmartPhone extends SmartDevice {

    public SmartPhone(String b, String m) {
        super(b, m);
    }

    @Override
    public void turnOn() {
        System.out.println("SmartPhone " + brand + " " + model + " is turning on");
    }

    @Override
    public void turnOff() {
        System.out.println("SmartPhone " + brand + " " + model + " is turning off");
    }
}

class SmartWatch extends SmartDevice {

    public SmartWatch(String b, String m) {
        super(b, m);
    }

    @Override
    public void turnOn() {
        System.out.println("SmartWatch " + brand + " " + model + " is turning on.");
    }

    @Override
    public void turnOff() {
        System.out.println("SmartWatch " + brand + " " + model + " is turning off.");
    }
}

public class SmartDevices {
    public static void main(String[] args) {

        SmartDevice d1 = new SmartPhone("Samsung", "S26 Ultra");
        SmartDevice d2 = new SmartWatch("Apple", "Watch Ultra");

        d1.turnOn();
        d1.turnOff();

        System.out.println();

        d2.turnOn();
        d2.turnOff();
    }
}