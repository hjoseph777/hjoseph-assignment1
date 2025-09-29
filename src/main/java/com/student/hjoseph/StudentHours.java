package com.student.hjoseph;

/**
 * Concrete implementation of DepartmentPerson representing a Student.
 * Students must attend all course hours including both lectures and lab sessions.
 * This class demonstrates inheritance and polymorphism by providing
 * specific implementation of abstract methods from the parent class.
 * 
 * Business Rule: Students are required to attend all course activities.
 * - Students attend both lecture hours and lab hours
 * - Total participating hours = total course hours (no reduction)
 * 
 * @author Harry Joseph
 * @version 1.0
 * @since 2025-09-28
 */
public class StudentHours extends DepartmentPerson {
    
    /**
     * Default constructor for Student.
     * Calls parent constructor to ensure proper initialization.
     */
    public StudentHours() {
        super();
    }
    
    /**
     * Parameterized constructor for Student with name.
     * Delegates to parent constructor for validation and initialization.
     * 
     * @param firstName The student's first name
     * @param lastName The student's last name
     * @throws IllegalArgumentException if names are invalid (handled by parent)
     */
    public StudentHours(String firstName, String lastName) {
        super(firstName, lastName);
    }
    
    /**
     * Calculates participating hours for students based on business rules.
     * Students must attend all course hours - both lectures and labs.
     * This method demonstrates polymorphism with different behavior than professors/TAs.
     * 
     * Algorithm:
     * Students participate in all course activities, so their participating
     * hours equals the total course hours without any reduction.
     * 
     * @param courseHours The total hours for the course (must be positive)
     * @return The number of hours the student participates (all course hours)
     * @throws IllegalArgumentException if courseHours is not positive
     */
    @Override
    public int getParticipatingHours(int courseHours) {
        // Input validation to ensure data integrity
        if (courseHours <= 0) {
            throw new IllegalArgumentException("Course hours must be positive");
        }
        
        // Students attend all course hours (lectures + labs)
        // No calculation needed - they participate in everything
        return courseHours;
    }
    
    /**
     * Returns the title for Student role.
     * This method demonstrates polymorphism and the Template Method pattern.
     * 
     * @return The string "Student"
     */
    @Override
    public String getTitle() {
        return "Student";
    }
}
