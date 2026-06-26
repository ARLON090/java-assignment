import java.util.List;

public class DashainPlanner {

    static void executeFestivalPlan(List<FestivalActivity> activities) {

        for (FestivalActivity activity : activities) {

            activity.displayOverview();

            try {
                activity.planActivity();
            } catch (InvalidGuestCountException e) {
                System.out.println("Planning Warning (Guests): " + e.getMessage());
            } catch (BudgetExceededException e) {
                System.out.println("Planning Warning (Budget): " + e.getMessage());
            } catch (NoRouteException e) {
                System.out.println("Planning Warning (Routes): " + e.getMessage());
            } catch (FestivalPlanningException e) {
                System.out.println("General Planning Error: " + e.getMessage());
            } finally {
                System.out.println("Activity planning attempt for " + activity.activityName + " completed.");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        List<FestivalActivity> activities = List.of(

            new TikaCeremony(10, "Grandfather", 30000),
            new TikaCeremony(3, "Grandmother", 30000),
            new TikaCeremony(10, "Father", 60000),

            new DeusiBhailo(List.of("Parbat"), 5, 5000),
            new DeusiBhailo(List.of(), 5, 5000)

        );

        executeFestivalPlan(activities);
    }
}