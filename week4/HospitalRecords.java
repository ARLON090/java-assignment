package week4;

class Patient {
    private String n;
    private int a;

    Patient(String n, int a) {
        this.n = n;
        this.a = a;
    }

    String getN() {
        return n;
    }

    int getA() {
        return a;
    }

    void getTreatmentPlan() {
        System.out.println("General treatment plan.");
    }
}

class InPatient extends Patient {
    private int rn;

    InPatient(String n, int a, int rn) {
        super(n, a);
        this.rn = rn;
    }

    @Override
    void getTreatmentPlan() {
        System.out.println("In Patient");
        System.out.println("Name: " + getN());
        System.out.println("Age: " + getA());
        System.out.println("Room No: " + rn);
    }
}

class OutPatient extends Patient {
    private String ad;

    OutPatient(String n, int a, String ad) {
        super(n, a);
        this.ad = ad;
    }

    @Override
    void getTreatmentPlan() {
        System.out.println("Out Patient");
        System.out.println("Name: " + getN());
        System.out.println("Age: " + getA());
        System.out.println("Appointment: " + ad);
    }
}

public class HospitalRecords {
    public static void main(String[] args) {

        Patient p1 = new InPatient("arlon", 19, 601);
        Patient p2 = new OutPatient("wasd", 20, "2026/06/27");

        p1.getTreatmentPlan();
        System.out.println();
        p2.getTreatmentPlan();
    }
}