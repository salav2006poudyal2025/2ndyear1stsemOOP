package workshop1222;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class EnrollmentService {

    // Map to hold which student is enrolled in which courses
    private Map<String, Set<String>> studentCourses = new HashMap<>();

    /**
     * Enrolls a student in a course.
     * @param studentUsername the username of the student
     * @param courseName the course to enroll in
     * @return true if enrollment successful, false if already enrolled
     */
    public boolean enrollStudent(String studentUsername, String courseName) {
        studentCourses.putIfAbsent(studentUsername, new HashSet<>());

        Set<String> courses = studentCourses.get(studentUsername);

        // If student already enrolled, return false
        if (courses.contains(courseName)) {
            return false;
        }

        courses.add(courseName);
        return true;
    }

    // Optional: helper method for testing
    public boolean isEnrolled(String studentUsername, String courseName) {
        return studentCourses.containsKey(studentUsername) &&
               studentCourses.get(studentUsername).contains(courseName);
    }
}
