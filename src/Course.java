/**
 * Course.java
 *
 * Represents a single course a student is registered for.
 * Demonstrates: encapsulation (private fields + getters/setters),
 * constructors, and simple string processing during validation.
 */
public class Course {

    private String courseCode;
    private String courseTitle;
    private int unit;

    public Course(String courseCode, String courseTitle, int unit) {
        // Trim whitespace and normalise casing so "cos201", " COS201 ",
        // "Cos201" are all stored the same way.
        this.courseCode = courseCode.trim().toUpperCase();
        this.courseTitle = capitalizeWords(courseTitle.trim());
        this.unit = unit;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getUnit() {
        return unit;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = capitalizeWords(courseTitle.trim());
    }

    public void setUnit(int unit) {
        this.unit = unit;
    }

    /**
     * Simple string-processing helper: capitalises the first letter of
     * every word in a title (e.g. "introduction to programming"
     * becomes "Introduction To Programming").
     */
    private String capitalizeWords(String text) {
        StringBuilder result = new StringBuilder();
        String[] words = text.split("\\s+");
        for (String word : words) {
            if (word.isEmpty()) continue;
            result.append(Character.toUpperCase(word.charAt(0)))
                  .append(word.substring(1).toLowerCase())
                  .append(" ");
        }
        return result.toString().trim();
    }

    /**
     * Converts a course into a single line of text so it can be written
     * to a file. Fields are separated by a pipe (|) delimiter.
     */
    public String toFileString() {
        return courseCode + "|" + courseTitle + "|" + unit;
    }

    /**
     * Rebuilds a Course object from a line previously produced by
     * toFileString(). Throws an exception if the line is malformed,
     * which the caller is expected to handle.
     */
    public static Course fromFileString(String line) throws IllegalArgumentException {
        String[] parts = line.split("\\|");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Malformed record: " + line);
        }
        String code = parts[0];
        String title = parts[1];
        int unit = Integer.parseInt(parts[2].trim());
        return new Course(code, title, unit);
    }

    @Override
    public String toString() {
        return String.format("%-10s | %-35s | %d unit(s)", courseCode, courseTitle, unit);
    }
}
