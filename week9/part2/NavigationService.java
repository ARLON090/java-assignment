package week9.part2;

public interface NavigationService {

    void navigate(String startPoint, String endPoint, RouteValidator validator)
            throws NavigationFailedException;
}

class NavigationFailedException extends Exception {

    NavigationFailedException(String message) {
        super(message);
    }
}