package workshop1222;

public class NotificationService {

    public boolean sendEmail(String email, String message) {

        // Basic email validation
        if (email == null || !isValidEmail(email)) {
            return false;
        }

        // Simulate sending email
        System.out.println("Sending email to: " + email);
        System.out.println("Message: " + message);

        // Assume email is sent successfully
        return true;
    }

    // Helper method to validate email format
    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }
}
