package week4;

class Vehicle {
    private String plateNumber;
    private double baseRate;

    Vehicle(String pn, double br) {
        this.plateNumber = pn;
        this.baseRate = br;
    }

    public void setBaseRate(double baseRate) {
        this.baseRate = baseRate;
    }

    double getBaseRate() {
        return baseRate;
    }

    void calculateRental(int days) {
        System.out.println("Your rent is:");
    }
}

class Car extends Vehicle {

    Car(String pn, double br) {
        super(pn, br);
    }

    @Override
    void calculateRental(int days) {
        double rental = getBaseRate() * days;
        System.out.println("Car Rent = " + rental);
    }
}

class Truck extends Vehicle {

    double loadfee;

    Truck(String pn, double br, double lf) {
        super(pn, br);
        this.loadfee = lf;
    }

    @Override
    void calculateRental(int days) {
        double rental = (getBaseRate() * days) + loadfee;
        System.out.println("Truck Rent = " + rental);
    }
}

class Bike extends Vehicle {

    Bike(String pn, double br) {
        super(pn, br);
    }

    @Override
    void calculateRental(int days) {
        double rental = getBaseRate();
        System.out.println("Bike Rent (fixed) = " + rental);
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        Car c1 = new Car("BA4907", 1000);
        Truck t1 = new Truck("BA24PA560", 800, 500);
        Bike b1 = new Bike("BA750", 3000);

        c1.calculateRental(1);  
        t1.calculateRental(5);  
        b1.calculateRental(10);  
    }
}