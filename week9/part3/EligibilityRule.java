package week9.part3;

@FunctionalInterface
public interface EligibilityRule {

    boolean isEligible(String studentId, String courseId)
            throws EnrollmentDeniedException;
}

class EnrollmentDeniedException extends Exception {

    EnrollmentDeniedException(String message) {
        super(message);
    }
}