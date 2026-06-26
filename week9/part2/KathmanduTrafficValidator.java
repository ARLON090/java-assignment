package week9.part2;

class SameLocationException extends InvalidRouteException {
    SameLocationException(String message) {
        super(message);
    }
}

public class KathmanduTrafficValidator implements RouteValidator {

    @Override
    public boolean isValidCommuteRoute(String origin, String destination, double distanceKm)
            throws InvalidRouteException {

        if (origin.equalsIgnoreCase(destination)) {
            throw new SameLocationException("Origin and destination cannot be the same!");
        }

        if (distanceKm < 0.1 || distanceKm > 30) {
            throw new InvalidRouteException("Distance " + distanceKm + "km is unrealistic for Kathmandu commute!");
        }

        return true;
    }

    public static void main(String[] args) {

        KathmanduTrafficValidator validator = new KathmanduTrafficValidator();

        try {
            boolean result = validator.isValidCommuteRoute("Boudha", "Gaushala", 4);
            System.out.println("Valid Route: " + result);
        } catch (SameLocationException e) {
            System.out.println(e.getMessage());
        } catch (InvalidRouteException e) {
            System.out.println(e.getMessage());
        }

        try {
            boolean result = validator.isValidCommuteRoute("Balaju", "Balaju", 6);
            System.out.println("Valid Route: " + result);
        } catch (SameLocationException e) {
            System.out.println(e.getMessage());
        } catch (InvalidRouteException e) {
            System.out.println(e.getMessage());
        }

        try {
            boolean result = validator.isValidCommuteRoute("Maitighar", "RNAC", 35);
            System.out.println("Valid Route: " + result);
        } catch (SameLocationException e) {
            System.out.println(e.getMessage());
        } catch (InvalidRouteException e) {
            System.out.println(e.getMessage());
        }
    }
}