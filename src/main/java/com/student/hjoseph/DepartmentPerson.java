package com.student.hjoseph;

/**
 * Abstract base class representing all department personnel.
 * Implements the ParticipateHoursCalculator interface to demonstrate polymorphism.
 * This class encapsulates common attributes and behaviors for all department members
 * while defining abstract methods that must be implemented by concrete subclasses.
 * 
 * @author Harry Joseph
 * @version 1.0
 * @since 2025-09-28
 */
public abstract class DepartmentPerson implements ParticipateHoursCalculator {
    /** Private fields to ensure proper encapsulation */
    private String firstName;
    private String lastName;
    private int totalHours;
    
    /**
     * Default constructor initializing a person with zero hours.
     * Demonstrates proper initialization of encapsulated fields.
     */
    public DepartmentPerson() {
        this.firstName = "";
        this.lastName = "";
        this.totalHours = 0;
    }
    
    /**
     * Parameterized constructor for creating a person with specified name.
     * Validates input to ensure data integrity.
     * 
     * @param firstName The person's first name (cannot be null or empty)
     * @param lastName The person's last name (cannot be null or empty)
     * @throws IllegalArgumentException if names are null or empty
     */
    public DepartmentPerson(String firstName, String lastName) {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be null or empty");
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be null or empty");
        }
        
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.totalHours = 0;
    }
    
    /**
     * Gets the person's first name.
     * Demonstrates proper encapsulation with getter method.
     * 
     * @return The first name
     */
    public String getFirstName() { 
        return firstName; 
    }
    
    /**
     * Sets the person's first name with validation.
     * Ensures data integrity through input validation.
     * 
     * @param firstName The new first name (cannot be null or empty)
     * @throws IllegalArgumentException if name is null or empty
     */
    public void setFirstName(String firstName) { 
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be null or empty");
        }
        this.firstName = firstName.trim(); 
    }
    
    /**
     * Gets the person's last name.
     * 
     * @return The last name
     */
    public String getLastName() { 
        return lastName; 
    }
    
    /**
     * Sets the person's last name with validation.
     * 
     * @param lastName The new last name (cannot be null or empty)
     * @throws IllegalArgumentException if name is null or empty
     */
    public void setLastName(String lastName) { 
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be null or empty");
        }
        this.lastName = lastName.trim(); 
    }
    
    /**
     * Gets the person's full name by concatenating first and last names.
     * Demonstrates method composition and encapsulation.
     * 
     * @return The full name as "FirstName LastName"
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    /**
     * Gets the total accumulated hours for this person.
     * Encapsulates the internal hours tracking.
     * 
     * @return The total hours
     */
    public int getTotalHours() { 
        return totalHours; 
    }
    
    /**
     * Adds hours to this person's total with validation.
     * Ensures data integrity by preventing negative hours.
     * 
     * @param hours The hours to add (must be non-negative)
     * @throws IllegalArgumentException if hours is negative
     */
    public void addHours(int hours) {
        if (hours < 0) {
            throw new IllegalArgumentException("Hours cannot be negative");
        }
        this.totalHours += hours;
    }
    
    /**
     * Abstract method to get the person's title/role.
     * Must be implemented by all concrete subclasses.
     * Demonstrates the Template Method pattern.
     * 
     * @return The person's title (Professor, TA, Student)
     */
    public abstract String getTitle();
    
    /**
     * Returns a formatted string representation of this person.
     * Uses the Template Method pattern by calling the abstract getTitle() method.
     * Demonstrates polymorphism in action.
     * 
     * @return Formatted string: "Title FirstName LastName TotalHours"
     */
    @Override
    public String toString() {
        return String.format("%s %s %d", getTitle(), getFullName(), totalHours);
    }
    
    /**
     * Determines equality based on full name and title.
     * Useful for avoiding duplicate entries.
     * 
     * @param obj The object to compare with
     * @return true if objects represent the same person
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        DepartmentPerson person = (DepartmentPerson) obj;
        return getFullName().equals(person.getFullName()) && 
               getTitle().equals(person.getTitle());
    }
    
    /**
     * Generates hash code based on full name and title.
     * Consistent with equals() method.
     * 
     * @return The hash code
     */
    @Override
    public int hashCode() {
        return (getFullName() + getTitle()).hashCode();
    }
}
