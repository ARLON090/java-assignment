package week9.part3;

class CourseEnrollmentManager {

    void enrollStudent(String studentId, String courseId, EligibilityRule rule) {

        System.out.println("Attempting to enroll " + studentId + " in " + courseId + "...");

        try {

            if (rule.isEligible(studentId, courseId)) {
                System.out.println("Enrollment successful for " + studentId + " in " + courseId + "! Happy learning!");
            } else {
                System.out.println("Not eligible");
            }

        } catch (EnrollmentDeniedException e) {
            System.out.println("Enrollment failed for " + studentId + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        EligibilityRule r1 = (studentId, courseId) -> {

            if (studentId.equals("SKILL999")) {
                throw new EnrollmentDeniedException("Student account suspended due to outstanding fees, Roshan!");
            }

            if (courseId.equals("JAVA101") && !studentId.startsWith("SKILL")) {
                throw new EnrollmentDeniedException("Invalid student ID format. Please use 'SKILL' prefix, Anisha!");
            }

            if (studentId.startsWith("SKILL") && courseId.equals("JAVA101")) {
                return true;
            }

            return false;
        };

        CourseEnrollmentManager s1 = new CourseEnrollmentManager();

        s1.enrollStudent("SKILL123", "JAVA101", r1);
        s1.enrollStudent("SKILL999", "JAVA101", r1);
        s1.enrollStudent("ABC123", "JAVA101", r1);
        s1.enrollStudent("SKILL456", "WEB101", r1);
    }
}