package week9.part2;

class CommutePlanner {

    static void planMyCommute(String origin, String destination,
            RouteValidator validator,
            NavigationService navigator) {

        System.out.println("Planning your commute from " + origin + " to " + destination + "...");

        try {
            navigator.navigate(origin, destination, validator);
        } catch (NavigationFailedException e) {

            if (e.getCause() != null) {
                System.out.println("Cannot plan: Invalid route details");
            } else {
                System.out.println("Cannot plan: GPS issue");
            }

        } finally {
            System.out.println("Commute planning for " + origin + " to " + destination + " completed.");
        }
    }

    public static void main(String[] args) {

        KathmanduTrafficValidator a1 = new KathmanduTrafficValidator();
        GPSNavigationModule b1 = new GPSNavigationModule();

        planMyCommute("Tokha", "Chabahil", a1, b1);
        System.out.println();

        planMyCommute("Tokha", "Tokha", a1, b1);
        System.out.println();

        planMyCommute("Kalanki", "Chabahil", a1, b1);
    }
}