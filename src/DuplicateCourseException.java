/**
 * DuplicateCourseException.java
 *
 * Custom checked exception thrown when a student tries to add a course
 * whose code already exists in their list. Demonstrates the use of
 * user-defined exceptions for meaningful error handling.
 */
public class DuplicateCourseException extends Exception {
    public DuplicateCourseException(String courseCode) {
        super("A course with code '" + courseCode + "' already exists in your list.");
    }
}
