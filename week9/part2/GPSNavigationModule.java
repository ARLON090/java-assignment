package week9.part2;

public class GPSNavigationModule implements NavigationService {

    @Override
    public void navigate(String startPoint, String endPoint, RouteValidator validator)
            throws NavigationFailedException {

        System.out.println("Attempting to navigate from " + startPoint + " to " + endPoint + "...");

        try {

            validator.isValidCommuteRoute(startPoint, endPoint,
                    simulatedDistance(startPoint, endPoint));

            if (startPoint.equalsIgnoreCase("Kalanki")) {
                throw new NavigationFailedException("GPS signal lost near Kalanki! Welcome to Kathmandu traffic!");
            }

            System.out.println("Navigation successful! Estimated time: 20 minutes (or 2 hours depending on traffic).");

        } catch (InvalidRouteException e) {
            throw new NavigationFailedException("Route validation failed!");
        }
    }

    private double simulatedDistance(String start, String end) {
        return 5.0;
    }

    public static void main(String[] args) {

        GPSNavigationModule g1 = new GPSNavigationModule();
        KathmanduTrafficValidator validator = new KathmanduTrafficValidator();

        try {
            g1.navigate("Boudha", "Patan", validator);
        } catch (NavigationFailedException e) {
            System.out.println(e.getMessage());
        }

        try {
            g1.navigate("Kalanki", "Balaju", validator);
        } catch (NavigationFailedException e) {
            System.out.println(e.getMessage());
        }

        try {
            g1.navigate("Tokha", "Tokha", validator);
        } catch (NavigationFailedException e) {
            System.out.println(e.getMessage());
        }
    }
}