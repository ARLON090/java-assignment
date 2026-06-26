import java.util.List;

class NoRouteException extends RuntimeException {
    NoRouteException(String message) {
        super(message);
    }
}

public class DeusiBhailo extends FestivalActivity {

    List<String> plannedRoutes;
    int numberOfPerformer;

    DeusiBhailo(List<String> plannedRoutes, int numberOfPerformer, double estimatedCost) {
        super("Deusi Bhailo Program", estimatedCost);
        this.plannedRoutes = plannedRoutes;
        this.numberOfPerformer = numberOfPerformer;
    }

    @Override
    public void planActivity() {

        if (plannedRoutes.isEmpty()) {
            throw new NoRouteException("No routes planned for Deusi Bhailo! Are we just singing in the living room?");
        }

        if (numberOfPerformer < 3) {
            throw new FestivalPlanningException("Need at least 3 performers for a proper Deusi Bhailo!");

        System.out.println("Deusi Bhailo program with " + numberOfPerformer
                + " performers planned for " + plannedRoutes.size() + " routes!");
    }

    public static void main(String[] args) {

        DeusiBhailo d1 = new DeusiBhailo(List.of("pokhara"), 3, 9000);
        DeusiBhailo d2 = new DeusiBhailo(List.of(), 3, 6000);
        DeusiBhailo d3 = new DeusiBhailo(List.of("parbat"), 2, 5000);

        try {
            d1.planActivity();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            d2.planActivity();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            d3.planActivity();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}