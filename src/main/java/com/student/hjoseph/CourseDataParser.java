package com.student.hjoseph;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for parsing course data from external resources.
 * This class demonstrates the Factory pattern by creating appropriate
 * DepartmentPerson objects based on role information in the data.
 * 
 * The class handles:
 * - Loading data from resource files (following Maven conventions)
 * - Parsing structured text data
 * - Creating polymorphic objects based on role
 * - Error handling and data validation
 * 
 * Data Format Expected:
 * "Role FirstName LastName Course Hours"
 * Example: "Professor Isaac Newton Physics 6"
 * 
 * Supported Roles: Professor, TA, Student
 * 
 * @author Harry Joseph
 * @version 1.0
 * @since 2025-09-28
 */
public class CourseDataParser {
    /** Path to the course data file in resources directory */
    private static final String COURSE_DATA_FILE = "/course_data.txt";
    
    /**
     * Private constructor to prevent instantiation.
     * This is a utility class with only static methods.
     */
    private CourseDataParser() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
    
    /**
     * Loads course data from the external resource file.
     * This method demonstrates proper resource management and error handling.
     * 
     * The method:
     * 1. Loads data from classpath resources
     * 2. Filters out empty lines and comments
     * 3. Handles I/O errors gracefully
     * 4. Returns data in a format suitable for processing
     * 
     * @return Array of course data strings, or empty array if file cannot be read
     */
    public static String[] getCourseData() {
        List<String> courseDataList = new ArrayList<>();
        
        try (InputStream inputStream = CourseDataParser.class.getResourceAsStream(COURSE_DATA_FILE)) {
            
            if (inputStream == null) {
                System.err.println("Error: Course data file not found: " + COURSE_DATA_FILE);
                System.err.println("Please ensure the file exists in src/main/resources/");
                return new String[0];
            }
            
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
                String line;
                int lineNumber = 0;
                
                while ((line = reader.readLine()) != null) {
                    lineNumber++;
                    line = line.trim();
                    
                    // Skip empty lines and comments (lines starting with #)
                    if (!line.isEmpty() && !line.startsWith("#")) {
                        courseDataList.add(line);
                    }
                }
                
                System.out.println("Successfully loaded " + courseDataList.size() + 
                                 " course records from " + lineNumber + " lines.");
            }
            
        } catch (IOException e) {
            System.err.println("Error reading course data file: " + e.getMessage());
            System.err.println("Returning empty dataset to prevent application crash.");
            return new String[0];
        }
        
        return courseDataList.toArray(new String[0]);
    }
    
    /**
     * Creates a DepartmentPerson object from a data line using Factory pattern.
     * This method demonstrates polymorphism by returning different concrete types
     * (Professor, TA, Student) all as the abstract DepartmentPerson type.
     * 
     * The method:
     * 1. Parses the role from the data line
     * 2. Extracts the person's name (handling multi-word names)
     * 3. Creates the appropriate concrete object based on role
     * 4. Validates the created object
     * 
     * Expected Format: "Role FirstName LastName Course Hours"
     * Example: "Professor Isaac Newton Physics 6"
     * 
     * @param dataLine The data line to parse (must not be null or empty)
     * @return A DepartmentPerson object of the appropriate type, or null if parsing fails
     * @throws IllegalArgumentException if dataLine is null or improperly formatted
     */
    public static DepartmentPerson createPersonFromData(String dataLine) {
        // Input validation
        if (dataLine == null || dataLine.trim().isEmpty()) {
            throw new IllegalArgumentException("Data line cannot be null or empty");
        }
        
        try {
            String[] parts = dataLine.trim().split("\\s+"); // Split on whitespace
            
            if (parts.length < 4) {
                throw new IllegalArgumentException("Data line must have at least 4 parts: Role Name Course Hours");
            }
            
            // Parse role (first part)
            String role = parts[0];
            
            // Parse name - format is: Role FirstName LastName Course Hours
            String firstName, lastName;
            
            if (parts.length == 5) {
                // Simple case: Role FirstName LastName Course Hours
                firstName = parts[1];
                lastName = parts[2];
            } else {
                // Handle multi-word names: Role First Middle Last Course Hours
                // Last part is hours, second to last is course
                // Build full name from parts 1 to length-2
                StringBuilder nameBuilder = new StringBuilder();
                for (int i = 1; i < parts.length - 2; i++) {
                    if (nameBuilder.length() > 0) {
                        nameBuilder.append(" ");
                    }
                    nameBuilder.append(parts[i]);
                }
                String fullName = nameBuilder.toString().trim();
                String[] nameParts = fullName.split("\\s+");
                
                if (nameParts.length < 2) {
                    throw new IllegalArgumentException("Name must have at least first and last name");
                }
                
                firstName = nameParts[0];
                lastName = nameParts[nameParts.length - 1];
            }
            
            // FACTORY PATTERN: Create appropriate person object based on role
            DepartmentPerson person = null;
            switch (role) {
                case "Professor":
                    person = new ProfessorHours(firstName, lastName);
                    break;
                case "TA":
                    person = new TeachingAssistantHours(firstName, lastName);
                    break;
                case "Student":
                    person = new StudentHours(firstName, lastName);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown role: " + role + 
                        ". Supported roles: Professor, TA, Student");
            }
            
            return person;
            
        } catch (Exception e) {
            System.err.println("Error parsing data line '" + dataLine + "': " + e.getMessage());
            return null; // Return null to allow graceful handling by caller
        }
    }
    
    /**
     * Extracts the hours value from a data line.
     * This method provides a clean separation of concerns by isolating
     * the hours extraction logic.
     * 
     * @param dataLine The data line to parse (must not be null or empty)
     * @return The hours value from the data line
     * @throws IllegalArgumentException if dataLine is invalid or hours cannot be parsed
     * @throws NumberFormatException if the hours value is not a valid integer
     */
    public static int getHoursFromData(String dataLine) {
        // Input validation
        if (dataLine == null || dataLine.trim().isEmpty()) {
            throw new IllegalArgumentException("Data line cannot be null or empty");
        }
        
        try {
            String[] parts = dataLine.trim().split("\\s+");
            
            if (parts.length < 2) {
                throw new IllegalArgumentException("Data line must contain hours information");
            }
            
            // Hours is always the last part
            String hoursStr = parts[parts.length - 1];
            int hours = Integer.parseInt(hoursStr);
            
            // Validate hours value
            if (hours <= 0) {
                throw new IllegalArgumentException("Hours must be positive, got: " + hours);
            }
            
            return hours;
            
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Invalid hours format in line: " + dataLine);
        }
    }
}
