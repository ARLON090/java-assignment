package week4;

class Device {
    String deviceName;

    Device(String dn) {
        this.deviceName = dn;
    }

    void operate() {
        System.out.println("Operating...");
    }
}

class Light extends Device {

    Light(String dn) {
        super(dn);
    }

    @Override
    void operate() {
        System.out.println(deviceName + ": Light is turned ON");
    }
}

class Thermostat extends Device {

    Thermostat(String dn) {
        super(dn);
    }

    @Override
    void operate() {
        System.out.println(deviceName + ": Temperature is set");
    }
}

class SecurityCamera extends Device {

    SecurityCamera(String dn) {
        super(dn);
    }

    @Override
    void operate() {
        System.out.println(deviceName + ": Recording started");
    }
}

public class SmartHomeSystem {
    public static void main(String[] args) {

        Device[] d = {
                new Light("LED"),
                new Thermostat("AC"),
                new SecurityCamera("Camera")
        };

        for (int i = 0; i < d.length; i++) {
            d[i].operate();
        }
    }
}