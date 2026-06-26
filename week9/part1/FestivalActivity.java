package part1;

class FestivalplanningException extends Exception {
    FestivalplanningException(String message) {
        super(message);
    }
}

public abstract class FestivalActivity {
    String activityName;
    double estimatedCost;

    FestivalActivity(String a, double e) {
        this.activityName = a;
        this.estimatedCost = e;
    }

    public abstract void planActivity() throws FestivalplanningException;

    void displayOverview() {
        System.out.println("Activity : " + activityName);
        System.out.println("Estimated Cost : " + estimatedCost);
    }

}