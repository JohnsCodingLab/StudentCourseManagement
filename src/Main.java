import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main.java
 *
 * Entry point of the Student Course Management System.
 * Presents a text-based menu, validates user input, and delegates all
 * real work to CourseManager / Course.
 *
 * The menu itself is displayed through a RECURSIVE method (showMenu),
 * which calls itself again after each completed operation instead of
 * being wrapped in a while-loop. Iteration (loops) is still used
 * elsewhere -- e.g. inside CourseManager.displayAllCourses() and for
 * repeatedly re-prompting on invalid input.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CourseManager manager = new CourseManager();
    private static final String DEFAULT_FILE = "courses.txt";

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println(" STUDENT COURSE MANAGEMENT SYSTEM - COS 201");
        System.out.println("==============================================");
        showMenu();
        System.out.println("Goodbye! Thanks for using the system.");
        scanner.close();
    }

    /**
     * Recursive menu display. Each call prints the menu, reads one
     * choice, performs the corresponding action, then calls itself
     * again -- unless the user chose to exit (base case).
     */
    private static void showMenu() {
        System.out.println("\nMAIN MENU");
        System.out.println("1. Add Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Search Course by Code");
        System.out.println("4. Compute Total Units");
        System.out.println("5. Save to File");
        System.out.println("6. Load from File");
        System.out.println("7. Exit Program");
        System.out.print("Enter your choice (1-7): ");

        int choice = readMenuChoice();

        switch (choice) {
            case 1 -> addCourseFlow();
            case 2 -> manager.displayAllCourses();
            case 3 -> searchCourseFlow();
            case 4 -> System.out.println("Total registered units: " + manager.computeTotalUnits());
            case 5 -> saveFlow();
            case 6 -> loadFlow();
            case 7 -> {
                return; // base case: stop recursing
            }
            default -> System.out.println("Invalid choice. Please enter a number from 1 to 7.");
        }

        showMenu(); // recursive case: show the menu again
    }

    /** Reads and validates the menu choice, re-prompting (via loop) on bad input. */
    private static int readMenuChoice() {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("That's not a valid number. Please enter a number from 1 to 7: ");
            }
        }
    }

    private static void addCourseFlow() {
        try {
            System.out.print("Enter course code (e.g. COS201): ");
            String code = scanner.nextLine();
            if (code.trim().isEmpty()) {
                throw new IllegalArgumentException("Course code cannot be empty.");
            }

            System.out.print("Enter course title: ");
            String title = scanner.nextLine();
            if (title.trim().isEmpty()) {
                throw new IllegalArgumentException("Course title cannot be empty.");
            }

            int unit = readUnit();

            Course course = new Course(code, title, unit);
            manager.addCourse(course);
            System.out.println("Course added successfully: " + course);

        } catch (DuplicateCourseException | IllegalArgumentException e) {
            System.out.println("Could not add course: " + e.getMessage());
        }
    }

    /** Validates that the unit entered is a positive whole number. */
    private static int readUnit() {
        while (true) {
            System.out.print("Enter number of units (e.g. 3): ");
            String input = scanner.nextLine().trim();
            try {
                int unit = Integer.parseInt(input);
                if (unit <= 0 || unit > 10) {
                    System.out.println("Units must be a whole number between 1 and 10.");
                    continue;
                }
                return unit;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number for units.");
            }
        }
    }

    private static void searchCourseFlow() {
        System.out.print("Enter course code to search for: ");
        String code = scanner.nextLine();
        if (code.trim().isEmpty()) {
            System.out.println("Course code cannot be empty.");
            return;
        }
        Course found = manager.searchCourseByCode(code);
        if (found != null) {
            System.out.println("Course found:");
            System.out.println(found);
        } else {
            System.out.println("No course with code '" + code.trim().toUpperCase() + "' was found.");
        }
    }

    private static void saveFlow() {
        if (manager.isEmpty()) {
            System.out.println("There are no courses to save yet.");
            return;
        }
        System.out.print("Enter filename to save to (press Enter for '" + DEFAULT_FILE + "'): ");
        String filename = scanner.nextLine().trim();
        if (filename.isEmpty()) filename = DEFAULT_FILE;

        try {
            manager.saveToFile(filename);
            System.out.println("Saved " + manager.size() + " course(s) to '" + filename + "'.");
        } catch (IOException e) {
            System.out.println("Failed to save file: " + e.getMessage());
        }
    }

    private static void loadFlow() {
        System.out.print("Enter filename to load from (press Enter for '" + DEFAULT_FILE + "'): ");
        String filename = scanner.nextLine().trim();
        if (filename.isEmpty()) filename = DEFAULT_FILE;

        try {
            manager.loadFromFile(filename);
            System.out.println("Loaded " + manager.size() + " course(s) from '" + filename + "'.");
        } catch (IOException e) {
            System.out.println("Failed to load file '" + filename + "': " + e.getMessage());
        }
    }
}
