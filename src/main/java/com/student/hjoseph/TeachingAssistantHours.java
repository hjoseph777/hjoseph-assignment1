package com.student.hjoseph;

/**
 * Concrete implementation of DepartmentPerson representing a Teaching Assistant (TA).
 * Teaching Assistants conduct only lab sessions, not lectures.
 * This class demonstrates inheritance and polymorphism by providing
 * specific implementation of abstract methods from the parent class.
 * 
 * Business Rule: TAs are responsible for lab supervision only.
 * - If course total hours > 4: TAs conduct 2 lab hours
 * - If course total hours <= 4: TAs conduct 1 lab hour
 * - TAs do not participate in lecture hours
 * 
 * @author Harry Joseph
 * @version 1.0
 * @since 2025-09-28
 */
public class TeachingAssistantHours extends DepartmentPerson {
    
    /**
     * Default constructor for Teaching Assistant.
     * Calls parent constructor to ensure proper initialization.
     */
    public TeachingAssistantHours() {
        super();
    }
    
    /**
     * Parameterized constructor for Teaching Assistant with name.
     * Delegates to parent constructor for validation and initialization.
     * 
     * @param firstName The TA's first name
     * @param lastName The TA's last name
     * @throws IllegalArgumentException if names are invalid (handled by parent)
     */
    public TeachingAssistantHours(String firstName, String lastName) {
        super(firstName, lastName);
    }
    
    /**
     * Calculates participating hours for TAs based on business rules.
     * TAs only participate in lab hours, not lecture hours.
     * This method demonstrates polymorphism with unique behavior for TAs.
     * 
     * Algorithm:
     * 1. Determine lab hours based on total course hours using business rules
     * 2. Return lab hours as TA's participating hours
     * 
     * Business Logic:
     * - Courses with > 4 total hours have 2 lab hours
     * - Courses with <= 4 total hours have 1 lab hour
     * - TAs supervise all lab hours but no lecture hours
     * 
     * @param courseHours The total hours for the course (must be positive)
     * @return The number of hours the TA participates (lab hours only)
     * @throws IllegalArgumentException if courseHours is not positive
     */
    @Override
    public int getParticipatingHours(int courseHours) {
        // Input validation to ensure data integrity
        if (courseHours <= 0) {
            throw new IllegalArgumentException("Course hours must be positive");
        }
        
        // Business logic: Determine lab hours based on total course hours
        // TAs conduct lab sessions only, not lectures
        int labHours = (courseHours > 4) ? 2 : 1;
        
        return labHours;
    }
    
    /**
     * Returns the title for Teaching Assistant role.
     * This method demonstrates polymorphism and the Template Method pattern.
     * 
     * @return The string "TA"
     */
    @Override
    public String getTitle() {
        return "TA";
    }
}
