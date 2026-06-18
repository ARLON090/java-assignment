package week4;

class Seat {
    private String seatNumber;

    Seat(String sn) {
        this.seatNumber = sn;
    }

    String getSeatNumber() {
        return seatNumber;
    }

    void bookSeat() {
        System.out.println("Seat Booked");
    }
}

class RegularSeat extends Seat {

    RegularSeat(String sn) {
        super(sn);
    }

    @Override
    void bookSeat() {
        System.out.println("Regular Seat");
        System.out.println("Seat Number: " + getSeatNumber());
        System.out.println("Booking Confirmed");
    }
}

class PremiumSeat extends Seat {
    double luxuryTax;

    PremiumSeat(String sn, double lt) {
        super(sn);
        this.luxuryTax = lt;
    }

    @Override
    void bookSeat() {
        System.out.println("Premium Seat");
        System.out.println("Seat Number: " + getSeatNumber());
        System.out.println("Snack Included");
        System.out.println("Luxury Tax: " + luxuryTax);
    }
}

public class TheaterBooking {
    public static void main(String[] args) {

        Seat s1 = new RegularSeat("B5");
        Seat s2 = new PremiumSeat("A11", 1500);

        s1.bookSeat();

        System.out.println();

        s2.bookSeat();
    }
}
