package workshop1222;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NotificationServiceTest {

    @Test
    public void testSendEmail_ValidEmail() {
        NotificationService service = new NotificationService();

        boolean result = service.sendEmail("user@example.com", "Hello!");
        Assertions.assertTrue(result, "Email should be sent successfully for a valid email");
    }

    @Test
    public void testSendEmail_InvalidEmail() {
        NotificationService service = new NotificationService();

        boolean result = service.sendEmail("invalid-email", "Hello!");
        Assertions.assertFalse(result, "Email should fail for an invalid email");
    }

    @Test
    public void testSendEmail_NullEmail() {
        NotificationService service = new NotificationService();

        boolean result = service.sendEmail(null, "Hello!");
        Assertions.assertFalse(result, "Email should fail if email is null");
    }
}
