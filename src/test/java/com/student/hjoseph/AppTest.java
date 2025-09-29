package com.student.hjoseph;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

/**
 * Comprehensive unit tests for the Department Hours Management System.
 * These tests verify all OOP principles, error handling, and business logic.
 * 
 * Test Coverage:
 * - Interface implementation and polymorphism
 * - Inheritance hierarchy correctness
 * - Encapsulation and data validation
 * - Business rule implementation
 * - Error handling and edge cases
 * - Input validation and robustness
 * 
 * @author Harry Joseph
 * @version 1.0
 * @since 2025-09-28
 */
public class AppTest {
    
    private ProfessorHours professor;
    private TeachingAssistantHours ta;
    private StudentHours student;
    
    /**
     * Set up test fixtures before each test.
     * Demonstrates proper test initialization.
     */
    @BeforeEach
    public void setUp() {
        professor = new ProfessorHours("Isaac", "Newton");
        ta = new TeachingAssistantHours("Marie", "Curie");
        student = new StudentHours("Amy", "Adams");
    }
    
    /**
     * Test polymorphism through interface implementation.
     * Verifies that all classes properly implement the interface.
     */
    @Test
    @DisplayName("Test polymorphism through interface implementation")
    public void testPolymorphismThroughInterface() {
        // All objects should be assignable to the interface type
        ParticipateHoursCalculator[] people = {
            professor, ta, student
        };
        
        // Test that polymorphic calls work correctly
        int[] expectedHours = {4, 2, 6}; // For 6-hour course
        
        for (int i = 0; i < people.length; i++) {
            int actualHours = people[i].getParticipatingHours(6);
            assertEquals(expectedHours[i], actualHours, 
                        "Polymorphic call failed for " + people[i].getClass().getSimpleName());
        }
    }
    
    /**
     * Test inheritance hierarchy and abstract class implementation.
     */
    @Test
    @DisplayName("Test inheritance hierarchy")
    public void testInheritanceHierarchy() {
        // Test that all objects inherit from DepartmentPerson
        assertTrue(professor instanceof DepartmentPerson, 
                  "Professor should inherit from DepartmentPerson");
        assertTrue(ta instanceof DepartmentPerson, 
                  "TA should inherit from DepartmentPerson");
        assertTrue(student instanceof DepartmentPerson, 
                  "Student should inherit from DepartmentPerson");
        
        // Test that all objects implement the interface
        assertTrue(professor instanceof ParticipateHoursCalculator, 
                  "Professor should implement ParticipateHoursCalculator");
        assertTrue(ta instanceof ParticipateHoursCalculator, 
                  "TA should implement ParticipateHoursCalculator");
        assertTrue(student instanceof ParticipateHoursCalculator, 
                  "Student should implement ParticipateHoursCalculator");
    }
    
    /**
     * Test business rules for Professor hours calculation.
     */
    @Test
    @DisplayName("Test Professor business rules")
    public void testProfessorBusinessRules() {
        // Test course with > 4 hours (lab hours = 2)
        assertEquals(4, professor.getParticipatingHours(6), 
                    "Professor 6-hour course should be 4 hours");
        assertEquals(3, professor.getParticipatingHours(5), 
                    "Professor 5-hour course should be 3 hours");
        
        // Test course with <= 4 hours (lab hours = 1)
        assertEquals(3, professor.getParticipatingHours(4), 
                    "Professor 4-hour course should be 3 hours");
        assertEquals(2, professor.getParticipatingHours(3), 
                    "Professor 3-hour course should be 2 hours");
        assertEquals(1, professor.getParticipatingHours(2), 
                    "Professor 2-hour course should be 1 hour");
    }
    
    /**
     * Test business rules for TA hours calculation.
     */
    @Test
    @DisplayName("Test TA business rules")
    public void testTABusinessRules() {
        // Test course with > 4 hours (lab hours = 2)
        assertEquals(2, ta.getParticipatingHours(6), 
                    "TA 6-hour course should be 2 hours");
        assertEquals(2, ta.getParticipatingHours(5), 
                    "TA 5-hour course should be 2 hours");
        
        // Test course with <= 4 hours (lab hours = 1)
        assertEquals(1, ta.getParticipatingHours(4), 
                    "TA 4-hour course should be 1 hour");
        assertEquals(1, ta.getParticipatingHours(3), 
                    "TA 3-hour course should be 1 hour");
        assertEquals(1, ta.getParticipatingHours(1), 
                    "TA 1-hour course should be 1 hour");
    }
    
    /**
     * Test business rules for Student hours calculation.
     */
    @Test
    @DisplayName("Test Student business rules")
    public void testStudentBusinessRules() {
        // Students attend all hours regardless of course size
        assertEquals(6, student.getParticipatingHours(6), 
                    "Student 6-hour course should be 6 hours");
        assertEquals(4, student.getParticipatingHours(4), 
                    "Student 4-hour course should be 4 hours");
        assertEquals(1, student.getParticipatingHours(1), 
                    "Student 1-hour course should be 1 hour");
        assertEquals(10, student.getParticipatingHours(10), 
                    "Student 10-hour course should be 10 hours");
    }
    
    /**
     * Test encapsulation through proper getter/setter behavior.
     */
    @Test
    @DisplayName("Test encapsulation")
    public void testEncapsulation() {
        DepartmentPerson person = new StudentHours("Test", "Person");
        
        // Test initial state
        assertEquals(0, person.getTotalHours(), "Initial total hours should be 0");
        assertEquals("Test", person.getFirstName(), "First name should be Test");
        assertEquals("Person", person.getLastName(), "Last name should be Person");
        assertEquals("Test Person", person.getFullName(), "Full name should be Test Person");
        
        // Test adding hours
        person.addHours(5);
        assertEquals(5, person.getTotalHours(), "Total hours should be 5 after adding 5");
        
        person.addHours(3);
        assertEquals(8, person.getTotalHours(), "Total hours should be 8 after adding 3 more");
        
        // Test name modification
        person.setFirstName("New");
        person.setLastName("Name");
        assertEquals("New Name", person.getFullName(), "Updated full name should be New Name");
    }
    
    /**
     * Test input validation and error handling.
     */
    @Test
    @DisplayName("Test input validation and error handling")
    public void testInputValidation() {
        // Test negative hours validation
        assertThrows(IllegalArgumentException.class, () -> {
            professor.getParticipatingHours(-1);
        }, "Should throw exception for negative hours");
        
        // Test zero hours validation
        assertThrows(IllegalArgumentException.class, () -> {
            ta.getParticipatingHours(0);
        }, "Should throw exception for zero hours");
        
        // Test null name validation
        assertThrows(IllegalArgumentException.class, () -> {
            new StudentHours(null, "Test");
        }, "Should throw exception for null first name");
        
        assertThrows(IllegalArgumentException.class, () -> {
            new ProfessorHours("Test", null);
        }, "Should throw exception for null last name");
        
        // Test empty name validation
        assertThrows(IllegalArgumentException.class, () -> {
            new TeachingAssistantHours("", "Test");
        }, "Should throw exception for empty first name");
    }
    
    /**
     * Test CourseDataParser functionality.
     */
    @Test
    @DisplayName("Test CourseDataParser functionality")
    public void testCourseDataParser() {
        // Test valid data parsing
        String validData = "Professor Isaac Newton Physics 6";
        DepartmentPerson person = CourseDataParser.createPersonFromData(validData);
        
        assertNotNull(person, "Parser should create person from valid data");
        assertTrue(person instanceof ProfessorHours, "Should create Professor type");
        assertEquals("Professor", person.getTitle(), "Professor title should be correct");
        assertEquals("Isaac Newton", person.getFullName(), "Name should be parsed correctly");
        
        // Test hours extraction
        int hours = CourseDataParser.getHoursFromData(validData);
        assertEquals(6, hours, "Hours should be extracted correctly");
    }
    
    /**
     * Integration test demonstrating the complete workflow.
     */
    @Test
    @DisplayName("Integration test - complete workflow")
    public void testCompleteWorkflow() {
        DepartmentHoursManagerApp app = new DepartmentHoursManagerApp();
        
        // This test verifies that the application can run without crashing
        assertDoesNotThrow(() -> {
            app.processAllCourseData();
        }, "Application should complete without errors");
    }
}