package week4;

class Ticket {
    private int ticketNumber;
    private double price;

    Ticket(int tn, double p) {
        this.ticketNumber = tn;
        this.price = p;
    }

    int getTicketNumber() {
        return ticketNumber;
    }

    double getPrice() {
        return price;
    }

    void generateTicket() {
        System.out.println("Ticket Generated");
    }
}

class BusTicket extends Ticket {
    int seatNumber;

    BusTicket(int tn, double p, int sn) {
        super(tn, p);
        this.seatNumber = sn;
    }

    @Override
    void generateTicket() {
        System.out.println("BUS TICKET");
        System.out.println("Ticket No: " + getTicketNumber());
        System.out.println("Price: " + getPrice());
        System.out.println("Seat No: " + seatNumber);
    }
}

class TrainTicket extends Ticket {
    String coachType;

    TrainTicket(int tn, double p, String ct) {
        super(tn, p);
        this.coachType = ct;
    }

    @Override
    void generateTicket() {
        System.out.println("TRAIN TICKET");
        System.out.println("Ticket No: " + getTicketNumber());
        System.out.println("Price: " + getPrice());
        System.out.println("Coach Type: " + coachType);
    }
}

class FlightTicket extends Ticket {
    String boardingGate;

    FlightTicket(int tn, double p, String bg) {
        super(tn, p);
        this.boardingGate = bg;
    }

    @Override
    void generateTicket() {
        System.out.println("FLIGHT TICKET");
        System.out.println("Ticket No: " + getTicketNumber());
        System.out.println("Price: " + getPrice());
        System.out.println("Boarding Gate: " + boardingGate);
    }
}

public class TicketSystem {
    public static void main(String[] args) {

        Ticket t1 = new BusTicket(101, 500, 12);
        Ticket t2 = new TrainTicket(102, 800, "AC");
        Ticket t3 = new FlightTicket(103, 5000, "G-7");

        t1.generateTicket();

        System.out.println();

        t2.generateTicket();

        System.out.println();

        t3.generateTicket();
    }
}