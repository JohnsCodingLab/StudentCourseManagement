import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * CourseManager.java
 *
 * Holds the internal structure (an ArrayList of Course objects) and every
 * operation that can be performed on it: add, display, search, total
 * units, save-to-file and load-from-file.
 */
public class CourseManager {

    private final List<Course> courses;

    public CourseManager() {
        this.courses = new ArrayList<>();
    }

    /**
     * Adds a new course after checking for duplicate course codes.
     * Uses iteration to scan the existing list.
     */
    public void addCourse(Course newCourse) throws DuplicateCourseException {
        for (Course c : courses) {
            if (c.getCourseCode().equals(newCourse.getCourseCode())) {
                throw new DuplicateCourseException(newCourse.getCourseCode());
            }
        }
        courses.add(newCourse);
    }

    /**
     * Displays every stored course. Uses iteration (a simple for-loop).
     */
    public void displayAllCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses have been added yet.");
            return;
        }
        System.out.println("----------------------------------------------------------------");
        System.out.printf("%-10s | %-35s | %s%n", "CODE", "TITLE", "UNITS");
        System.out.println("----------------------------------------------------------------");
        for (int i = 0; i < courses.size(); i++) {
            System.out.println(courses.get(i));
        }
        System.out.println("----------------------------------------------------------------");
    }

    /**
     * Public entry point for searching a course by code.
     * Delegates to a RECURSIVE helper method (searchRecursive) that
     * walks the list one index at a time instead of using a loop.
     */
    public Course searchCourseByCode(String code) {
        String target = code.trim().toUpperCase();
        return searchRecursive(target, 0);
    }

    /**
     * Recursive search: base case is either an empty list (index out of
     * range) or a match at the current index. The recursive case moves
     * to the next index.
     */
    private Course searchRecursive(String target, int index) {
        if (index >= courses.size()) {
            return null; // base case: reached the end, not found
        }
        Course current = courses.get(index);
        if (current.getCourseCode().equals(target)) {
            return current; // base case: found it
        }
        return searchRecursive(target, index + 1); // recursive case
    }

    /**
     * Public entry point for computing total registered units.
     * Delegates to a RECURSIVE helper so the assignment's "recursive
     * feature" requirement is satisfied by a genuinely useful function
     * rather than only the menu loop.
     */
    public int computeTotalUnits() {
        return totalUnitsRecursive(0);
    }

    private int totalUnitsRecursive(int index) {
        if (index >= courses.size()) {
            return 0; // base case
        }
        return courses.get(index).getUnit() + totalUnitsRecursive(index + 1); // recursive case
    }

    /**
     * Saves every course to a plain text file, one course per line.
     * Wrapped in try/catch so IOExceptions are handled gracefully.
     */
    public void saveToFile(String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Course c : courses) {
                writer.write(c.toFileString());
                writer.newLine();
            }
        }
    }

    /**
     * Loads courses from a previously saved file, replacing the current
     * in-memory list. Skips and reports any malformed lines instead of
     * crashing the whole program.
     */
    public void loadFromFile(String filename) throws IOException {
        List<Course> loaded = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) continue;
                try {
                    loaded.add(Course.fromFileString(line));
                } catch (IllegalArgumentException e) {
                    System.out.println("Skipping malformed line " + lineNumber + ": " + e.getMessage());
                }
            }
        }
        courses.clear();
        courses.addAll(loaded);
    }

    public boolean isEmpty() {
        return courses.isEmpty();
    }

    public int size() {
        return courses.size();
    }
}
