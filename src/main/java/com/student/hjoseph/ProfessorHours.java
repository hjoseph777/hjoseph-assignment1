package com.student.hjoseph;

/**
 * Concrete implementation of DepartmentPerson representing a Professor.
 * Professors attend only lecture hours, not lab sessions.
 * This class demonstrates inheritance and polymorphism by providing
 * specific implementation of abstract methods from the parent class.
 * 
 * Business Rule: Professors conduct lectures but do not supervise labs.
 * - If course total hours > 4: lab hours = 2, lecture hours = total - 2
 * - If course total hours <= 4: lab hours = 1, lecture hours = total - 1
 * 
 * @author Harry Joseph
 * @version 1.0
 * @since 2025-09-28
 */
public class ProfessorHours extends DepartmentPerson {
    
    /**
     * Default constructor for Professor.
     * Calls parent constructor to ensure proper initialization.
     */
    public ProfessorHours() {
        super();
    }
    
    /**
     * Parameterized constructor for Professor with name.
     * Delegates to parent constructor for validation and initialization.
     * 
     * @param firstName The professor's first name
     * @param lastName The professor's last name
     * @throws IllegalArgumentException if names are invalid (handled by parent)
     */
    public ProfessorHours(String firstName, String lastName) {
        super(firstName, lastName);
    }
    
    /**
     * Calculates participating hours for professors based on business rules.
     * Professors only participate in lecture hours, not lab hours.
     * This method demonstrates polymorphism - each subclass provides its own implementation.
     * 
     * Algorithm:
     * 1. Determine lab hours based on total course hours
     * 2. Calculate lecture hours by subtracting lab hours from total
     * 3. Return lecture hours (professor's participating hours)
     * 
     * @param courseHours The total hours for the course (must be positive)
     * @return The number of hours the professor participates (lecture hours only)
     * @throws IllegalArgumentException if courseHours is not positive
     */
    @Override
    public int getParticipatingHours(int courseHours) {
        // Input validation to ensure data integrity
        if (courseHours <= 0) {
            throw new IllegalArgumentException("Course hours must be positive");
        }
        
        // Business logic: Calculate lab hours based on total course hours
        int labHours = (courseHours > 4) ? 2 : 1;
        
        // Professors attend only lecture hours (total - lab hours)
        int lectureHours = courseHours - labHours;
        
        // Ensure we never return negative hours (defensive programming)
        return Math.max(0, lectureHours);
    }
    
    /**
     * Returns the title for Professor role.
     * This method demonstrates polymorphism and the Template Method pattern.
     * 
     * @return The string "Professor"
     */
    @Override
    public String getTitle() {
        return "Professor";
    }
}
