package com.student.hjoseph;

/**
 * Interface defining the contract for calculating participating hours.
 * This interface demonstrates the principle of abstraction in OOP by defining
 * a common behavior that all department personnel must implement, while allowing
 * each type (Professor, TA, Student) to provide their own specific calculation logic.
 * 
 * This interface enables polymorphism - client code can work with any implementer
 * without knowing the specific type, and the correct calculation method will be
 * called at runtime based on the actual object type.
 * 
 * Design Pattern: Strategy Pattern
 * Each implementing class provides a different strategy for calculating hours.
 * 
 * @author Harry Joseph
 * @version 1.0
 * @since 2025-09-28
 */
public interface ParticipateHoursCalculator {
    
    /**
     * Calculates the number of hours this person participates in a course.
     * Different roles have different participation patterns:
     * - Professors: Only lecture hours
     * - TAs: Only lab hours  
     * - Students: All hours (lectures + labs)
     * 
     * This method demonstrates polymorphism - the same method signature
     * produces different behaviors based on the implementing class.
     * 
     * Implementation Requirements:
     * - Must validate that courseHours is positive
     * - Must return a non-negative result
     * - Should handle edge cases gracefully
     * 
     * @param courseHours The total hours for the course (must be positive)
     * @return The number of hours this person participates in the course
     * @throws IllegalArgumentException if courseHours is not positive
     */
    int getParticipatingHours(int courseHours);
}