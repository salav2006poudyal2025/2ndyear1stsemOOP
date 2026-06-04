package workshop1222;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EnrollmentServiceTest {

    private EnrollmentService enrollmentService;

    @BeforeEach
    public void setup() {
        enrollmentService = new EnrollmentService();
    }

    @Test
    public void testEnrollStudent_Success() {
        boolean result = enrollmentService.enrollStudent("alice", "Math101");
        Assertions.assertTrue(result, "Student should be enrolled successfully");
        Assertions.assertTrue(enrollmentService.isEnrolled("alice", "Math101"), "Enrollment should be recorded");
    }

    @Test
    public void testEnrollStudent_AlreadyEnrolled() {
        enrollmentService.enrollStudent("bob", "Physics101");
        boolean result = enrollmentService.enrollStudent("bob", "Physics101");
        Assertions.assertFalse(result, "Student should not be enrolled again in the same course");
    }

    @Test
    public void testEnrollStudent_MultipleCourses() {
        enrollmentService.enrollStudent("charlie", "History101");
        enrollmentService.enrollStudent("charlie", "Math101");

        Assertions.assertTrue(enrollmentService.isEnrolled("charlie", "History101"));
        Assertions.assertTrue(enrollmentService.isEnrolled("charlie", "Math101"));
    }
}
