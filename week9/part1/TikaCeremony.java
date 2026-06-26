package part1;

class InvalidGuestCountException extends RuntimeException {
    public InvalidGuestCountException(String message) {
        super(message);
    }
}

class BudgetExceededException extends RuntimeException {
    public BudgetExceededException(String message) {
        super(message);
    }
}

class TikaCeremony extends FestivalActivity {

    int expectedGuests;
    String mainFamilyElder;

    TikaCeremony(int expectedGuests, String mainFamilyElder, double estimatedCost) {
        super("Tika Ceremony", estimatedCost);
        this.expectedGuests = expectedGuests;
        this.mainFamilyElder = mainFamilyElder;
    }

    @Override
    void planActivity() {

        if (expectedGuests < 5) {
            throw new InvalidGuestCountException("Not enough guests for a lively Tika!");
        }

        if (estimatedCost > 50000) {
            throw new BudgetExceededException("Tika budget too high!");
        }

        System.out.println("Tika ceremony with " + mainFamilyElder +
                " planned successfully for " + expectedGuests + " guests!");
    }

    public static void main(String[] args) {

        TikaCeremony t1 = new TikaCeremony(9, "Grandfather", 30000);
        TikaCeremony t2 = new TikaCeremony(5, "Grandmother", 40000);
        TikaCeremony t3 = new TikaCeremony(10, "Father", 80000);

        try {
            t1.planActivity();
        } catch (InvalidGuestCountException | BudgetExceededException e) {
            System.out.println(e.getMessage());
        }

        try {
            t2.planActivity();
        } catch (InvalidGuestCountException | BudgetExceededException e) {
            System.out.println(e.getMessage());
        }

        try {
            t3.planActivity();
        } catch (InvalidGuestCountException | BudgetExceededException e) {
            System.out.println(e.getMessage());
        }
    }
}