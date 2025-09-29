package com.student.hjoseph;

/**
 * Main application class for managing department personnel hours.
 * This class serves as the entry point and orchestrates the entire process of:
 * 1. Loading course data from external resources
 * 2. Processing data using polymorphism and inheritance
 * 3. Aggregating hours for unique individuals across multiple courses
 * 4. Displaying results in a formatted, user-friendly manner
 * 
 * Design Patterns Used:
 * - Template Method: Through abstract base class and interface
 * - Strategy Pattern: Different hour calculation strategies for each role
 * - Factory Pattern: Object creation through CourseDataParser
 * 
 * Key OOP Principles Demonstrated:
 * - Encapsulation: Private fields and controlled access
 * - Inheritance: Class hierarchy with abstract base class
 * - Polymorphism: Interface implementation and method overriding
 * - Abstraction: Interface definition and abstract methods
 * 
 * @author Harry Joseph
 * @version 1.0
 * @since 2025-09-28
 */
public class DepartmentHoursManagerApp {
    /** Maximum number of unique people the system can handle */
    private static final int MAX_PEOPLE = 50;
    
    /** Array to store unique department personnel (avoiding ArrayList as per requirements) */
    private final DepartmentPerson[] people;
    
    /** Current count of people in the array */
    private int count;
    
    /**
     * Default constructor initializing the application.
     * Sets up the internal data structures for managing personnel.
     */
    public DepartmentHoursManagerApp() {
        this.people = new DepartmentPerson[MAX_PEOPLE];
        this.count = 0;
    }
    
    /**
     * Main processing method that demonstrates the power of polymorphism.
     * This method:
     * 1. Loads course data from external source
     * 2. Creates appropriate objects using polymorphism
     * 3. Calculates hours using interface methods (demonstrates polymorphism)
     * 4. Aggregates data for unique individuals
     * 
     * Exception Safety: Handles potential errors gracefully without crashing
     */
    public void processAllCourseData() {
        try {
            String[] data = CourseDataParser.getCourseData();
            
            if (data == null || data.length == 0) {
                System.err.println("Warning: No course data available to process.");
                return;
            }
            
            System.out.println("Processing " + data.length + " course records...");
            
            for (String line : data) {
                try {
                    // Demonstrate polymorphism: createPersonFromData returns different
                    // concrete types but we treat them all as DepartmentPerson
                    DepartmentPerson person = CourseDataParser.createPersonFromData(line);
                    if (person == null) {
                        System.err.println("Warning: Could not parse line: " + line);
                        continue;
                    }
                    
                    int courseHours = CourseDataParser.getHoursFromData(line);
                    
                    // POLYMORPHISM IN ACTION: This call resolves to different methods
                    // at runtime based on the actual object type (Professor, TA, Student)
                    int participatingHours = person.getParticipatingHours(courseHours);
                    
                    // Find existing person to aggregate hours across multiple courses
                    DepartmentPerson existing = findPerson(person.getFullName(), person.getTitle());
                    if (existing != null) {
                        existing.addHours(participatingHours);
                    } else {
                        person.addHours(participatingHours);
                        addPerson(person);
                    }
                    
                } catch (Exception e) {
                    System.err.println("Error processing line '" + line + "': " + e.getMessage());
                    // Continue processing other lines even if one fails
                }
            }
            
            System.out.println("Successfully processed data for " + count + " unique individuals.");
            
        } catch (Exception e) {
            System.err.println("Critical error during data processing: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Finds an existing person in the array by name and title.
     * This method demonstrates encapsulation by keeping the search logic private.
     * 
     * @param name The full name to search for
     * @param title The title/role to search for
     * @return The found person or null if not found
     */
    private DepartmentPerson findPerson(String name, String title) {
        // Input validation for defensive programming
        if (name == null || title == null) {
            return null;
        }
        
        for (int i = 0; i < count; i++) {
            if (people[i] != null && 
                people[i].getFullName().equals(name) && 
                people[i].getTitle().equals(title)) {
                return people[i];
            }
        }
        return null;
    }
    
    /**
     * Adds a new person to the internal array with bounds checking.
     * Demonstrates encapsulation and defensive programming.
     * 
     * @param person The person to add (must not be null)
     * @return true if person was added successfully, false if array is full
     */
    private boolean addPerson(DepartmentPerson person) {
        // Input validation
        if (person == null) {
            System.err.println("Warning: Attempted to add null person");
            return false;
        }
        
        // Bounds checking
        if (count >= MAX_PEOPLE) {
            System.err.println("Warning: Maximum capacity reached. Cannot add more people.");
            return false;
        }
        
        people[count++] = person;
        return true;
    }
    
    /**
     * Displays all processed personnel with their total hours.
     * Uses polymorphism through toString() method - each object type
     * may format its output differently.
     * 
     * Output is formatted for clear readability and professional presentation.
     */
    public void displayAllPeople() {
        System.out.println();
        System.out.println("=".repeat(50));
        System.out.println("         DEPARTMENT HOURS SUMMARY");
        System.out.println("=".repeat(50));
        
        if (count == 0) {
            System.out.println("No personnel data to display.");
            return;
        }
        
        // Display header
        System.out.printf("%-15s %-20s %s%n", "ROLE", "NAME", "TOTAL HOURS");
        System.out.println("-".repeat(50));
        
        // POLYMORPHISM: toString() calls resolve to appropriate implementations
        for (int i = 0; i < count; i++) {
            if (people[i] != null) {
                // Format output for better readability
                System.out.printf("%-15s %-20s %d%n", 
                    people[i].getTitle(), 
                    people[i].getFullName(), 
                    people[i].getTotalHours());
            }
        }
        
        System.out.println("-".repeat(50));
        System.out.println("Total individuals processed: " + count);
        System.out.println("=".repeat(50));
    }
    
    /**
     * Application entry point demonstrating the complete workflow.
     * This method orchestrates the entire process and handles any critical errors.
     * 
     * The application is designed to be input-proof and handle various error conditions:
     * - Missing data files
     * - Malformed data
     * - Runtime exceptions
     * - Resource limitations
     * 
     * @param args Command line arguments (not used in this application)
     */
    public static void main(String[] args) {
        System.out.println("Department Hours Management System");
        System.out.println("Starting application...");
        
        try {
            // Create application instance
            DepartmentHoursManagerApp app = new DepartmentHoursManagerApp();
            
            // Process all course data using polymorphism and inheritance
            app.processAllCourseData();
            
            // Display results with formatted output
            app.displayAllPeople();
            
            System.out.println("\nApplication completed successfully!");
            
        } catch (Exception e) {
            System.err.println("\nCritical application error: " + e.getMessage());
            System.err.println("Please contact support for assistance.");
            e.printStackTrace();
            
            // Exit with error code to indicate failure
            System.exit(1);
        }
    }
}
