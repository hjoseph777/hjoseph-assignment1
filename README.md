# Department Hours Management System – Java OOP Polymorphism Demo

## Project Details
- Author: Harry Joseph
- Course: Data Structures & Algorithms - CPAN-211-RNA
- Created: 2025-09-28
- Platform: Java 21 LTS + Maven
- Build Tool: Apache Maven 3.6.3+
- IDE: VS Code with Java Extension Pack
- Concepts Demonstrated: Inheritance, Polymorphism, Abstract Classes, Interfaces

## Overview
The Department Hours Management System demonstrates core Object-Oriented Programming concepts in Java, specifically inheritance, polymorphism, and interface implementation. The project showcases how different department personnel types can be stored in a single collection and have their participating hours calculated differently through polymorphic method calls.

## 📥 Quick Download

**Get the complete project instantly:**

[![Download Department Hours App](https://img.shields.io/badge/Download-hjoseph--assignment1.zip-blue?style=for-the-badge&logo=download)](https://github.com/hjoseph777/hjoseph-assignment1/releases/download/v1/hjoseph-assignment1.zip)

*Complete Java 21 Maven project with OOP polymorphism demo ready to run*

## 🎓 Quick Start

## Important: Where your core OOP code lives
- The interface contract is in [`src/main/java/com/student/hjoseph/ParticipateHoursCalculator.java`](src/main/java/com/student/hjoseph/ParticipateHoursCalculator.java) defining hour calculation contract
- The abstract base class is in [`src/main/java/com/student/hjoseph/DepartmentPerson.java`](src/main/java/com/student/hjoseph/DepartmentPerson.java) with common properties and abstract methods
- Professor implementation is in [`src/main/java/com/student/hjoseph/ProfessorHours.java`](src/main/java/com/student/hjoseph/ProfessorHours.java) with lecture-only hour logic
- TA implementation is in [`src/main/java/com/student/hjoseph/TeachingAssistantHours.java`](src/main/java/com/student/hjoseph/TeachingAssistantHours.java) with lab-only hour logic
- Student implementation is in [`src/main/java/com/student/hjoseph/StudentHours.java`](src/main/java/com/student/hjoseph/StudentHours.java) with all-hours attendance
- The main application is in [`src/main/java/com/student/hjoseph/DepartmentHoursManagerApp.java`](src/main/java/com/student/hjoseph/DepartmentHoursManagerApp.java) demonstrating polymorphism

## Project Explorer
An interactive, collapsible view of the codebase. Click file names to explore the implementation.

<details open>
   <summary><strong>src/main/java/com/student/hjoseph/ – Core Application Classes</strong></summary>

   - 📁 <strong>com.student.hjoseph</strong>
      - 📋 [`ParticipateHoursCalculator.java`](src/main/java/com/student/hjoseph/ParticipateHoursCalculator.java) – **Interface defining hour calculation contract**
      - 👤 [`DepartmentPerson.java`](src/main/java/com/student/hjoseph/DepartmentPerson.java) – **Abstract base class for all personnel types**
      - 🎓 [`ProfessorHours.java`](src/main/java/com/student/hjoseph/ProfessorHours.java) – **Professors with lecture-only hours**
      - 👨‍🔬 [`TeachingAssistantHours.java`](src/main/java/com/student/hjoseph/TeachingAssistantHours.java) – **TAs with lab-only hours**
      - 📚 [`StudentHours.java`](src/main/java/com/student/hjoseph/StudentHours.java) – **Students attending all hours**
      - 📊 [`CourseDataParser.java`](src/main/java/com/student/hjoseph/CourseDataParser.java) – **Data parsing and object factory**
      - 🏫 [`DepartmentHoursManagerApp.java`](src/main/java/com/student/hjoseph/DepartmentHoursManagerApp.java) – **Main application demonstrating polymorphism**
</details>

<details>
   <summary><strong>src/main/resources/ – External Data</strong></summary>

   - 📁 <strong>resources</strong>
      - 📄 [`course_data.txt`](src/main/resources/course_data.txt) – Course and personnel data
</details>

<details>
   <summary><strong>src/test/java/com/student/hjoseph/ – Unit Tests</strong></summary>

   - 📁 <strong>test/com.student.hjoseph</strong>
      - 🧪 [`AppTest.java`](src/test/java/com/student/hjoseph/AppTest.java) – JUnit 5 comprehensive test suite
</details>

<details>
   <summary><strong>Configuration & Build Files</strong></summary>

   - ⚙️ [`pom.xml`](pom.xml) – Maven configuration with Java 21 setup
   - 📁 <strong>target/</strong> – Compiled classes and build artifacts
   - 📝 [`README.md`](README.md) – Documentation (this file)
  
</details>

## File Structure

```text
hjoseph-assignment1/
├── 📁 src/                                      # Source code directory
│   ├── 📁 main/java/com/student/hjoseph/        # Main application package
│   │   ├── 📋 ParticipateHoursCalculator.java   # Interface contract
│   │   ├── 👤 DepartmentPerson.java             # Abstract base class
│   │   ├── 🎓 ProfessorHours.java               # Professor implementation
│   │   ├── 👨‍🔬 TeachingAssistantHours.java        # TA implementation  
│   │   ├── 📚 StudentHours.java                 # Student implementation
│   │   ├── 📊 CourseDataParser.java             # Data parsing factory
│   │   └── 🏫 DepartmentHoursManagerApp.java    # Main application
│   │
│   ├── 📁 main/resources/                       # External resources
│   │   └── 📄 course_data.txt                   # Course and personnel data
│   │
│   └── 📁 test/java/com/student/hjoseph/        # Test package
│       └── 🧪 AppTest.java                      # JUnit 5 comprehensive tests
│
├── 📁 target/                                   # Maven build output
│   ├── 📁 classes/                              # Compiled .class files
│   └── 📁 test-classes/                         # Compiled test files
│
├── ⚙️ pom.xml                                   # Maven project configuration
├── 📝 README.md                                 # Documentation (this file)
└── 📄 Example.md                                # Template reference
```

### Quick Code Reference
| Icon | Type | Class | Purpose |
|------|------|-------|---------|
| 📋 | Interface | [`ParticipateHoursCalculator.java`](src/main/java/com/student/hjoseph/ParticipateHoursCalculator.java) | **Hour calculation contract** |
| 👤 | Abstract | [`DepartmentPerson.java`](src/main/java/com/student/hjoseph/DepartmentPerson.java) | **Base class with common properties** |
| 🎓 | Concrete | [`ProfessorHours.java`](src/main/java/com/student/hjoseph/ProfessorHours.java) | **Lecture-only hour calculation** |
| 👨‍🔬 | Concrete | [`TeachingAssistantHours.java`](src/main/java/com/student/hjoseph/TeachingAssistantHours.java) | **Lab-only hour calculation** |
| 📚 | Concrete | [`StudentHours.java`](src/main/java/com/student/hjoseph/StudentHours.java) | **All-hours attendance** |
| 📊 | Factory | [`CourseDataParser.java`](src/main/java/com/student/hjoseph/CourseDataParser.java) | **Data parsing and object creation** |
| 🏫 | Main | [`DepartmentHoursManagerApp.java`](src/main/java/com/student/hjoseph/DepartmentHoursManagerApp.java) | **Polymorphism demonstration** |
| 🧪 | Test | [`AppTest.java`](src/test/java/com/student/hjoseph/AppTest.java) | JUnit 5 comprehensive test suite |
| ⚙️ | Config | [`pom.xml`](pom.xml) | Maven build configuration |

## Key OOP Concepts Demonstrated

### 1. **Inheritance** 🔗
- `ProfessorHours`, `TeachingAssistantHours`, and `StudentHours` all extend the abstract `DepartmentPerson` class
- Common properties (`firstName`, `lastName`, `totalHours`) inherited from parent
- Specialized behavior in each subclass for hour calculations

### 2. **Polymorphism** 🔄
- Same method call (`getParticipatingHours()`) works on all personnel objects
- Different implementations in `ProfessorHours` vs `TeachingAssistantHours` vs `StudentHours`
- Runtime method resolution based on object type

### 3. **Interface Implementation** 📋
- `ParticipateHoursCalculator` interface defines the contract
- All personnel types implement the interface
- Enables polymorphic collections and method calls

### 4. **Abstract Classes** 📋
- `DepartmentPerson` class cannot be instantiated directly
- Defines contract that subclasses must implement
- Provides common functionality while enforcing specialization

## Complete Program Output

**Live execution results showing all 8 unique personnel and polymorphism in action:**

```
Department Hours Management System
Starting application...
Successfully loaded 14 course records from 14 lines.
Processing 14 course records...
Successfully processed data for 8 unique individuals.

==================================================
         DEPARTMENT HOURS SUMMARY
==================================================
ROLE            NAME                 TOTAL HOURS
--------------------------------------------------
Professor       Isaac Newton         7
TA              Marie Curie          4
Student         Amy Adams            7
Student         Will Smith           16
Student         Brad Pitt            12
Professor       Dmitri Mendeleev     4
TA              Carl Gauss           1
Professor       Adam Smith           2
--------------------------------------------------
Total individuals processed: 8
==================================================

Application completed successfully!
```

*✅ **Program Successfully Executed** - Complete output showing 8 unique individuals with polymorphic hour calculations*

## Features

### 🎓 Personnel Hour Management
- **8 unique individuals** across multiple courses
- **Polymorphic array storage** - all personnel in single collection
- **Role-specific hour logic** - professors, TAs, and students calculated differently

### 🎓 Professor Hours
- Lecture-only participation model
- Calculation: Total course hours minus lab hours
- Business rule: If course > 4 hours, lab = 2; else lab = 1

### 👨‍🔬 Teaching Assistant Hours  
- Lab-only supervision model
- Direct lab hour calculation
- Business rule: If course > 4 hours, TA gets 2 hours; else 1 hour

### 📚 Student Hours
- Full participation requirement
- All course hours (lectures + labs)
- No reduction in required attendance

### 📊 Business Intelligence
- Total hour aggregation across multiple courses
- Individual personnel hour breakdown
- Clear role categorization and reporting

## 📊 Business Rules

### Hour Calculation Logic:
- **Professors**: Attend only lecture hours (total hours - lab hours)
- **Teaching Assistants**: Conduct only lab hours
- **Students**: Attend all hours (lectures + labs)

### Lab Hours Determination:
- If total course hours > 4: lab hours = 2
- If total course hours ≤ 4: lab hours = 1

### Example (Physics - 6 hours):
- Professor: 4 hours (6 - 2 lab hours)
- TA: 2 hours (lab hours only)
- Student: 6 hours (all hours)

## 🚀 Features

### Core Functionality:
- ✅ **External Data Processing** - Loads course data from `src/main/resources/course_data.txt`
- ✅ **Polymorphic Object Creation** - Factory pattern creates appropriate personnel objects
- ✅ **Role-Specific Calculations** - Each role implements unique hour calculation logic
- ✅ **Multi-Course Aggregation** - Combines hours for individuals across multiple courses
- ✅ **Professional Output** - Formatted display with clear role identification

### Error Handling & Validation:
- ✅ **Input Validation** - All methods validate parameters and handle edge cases
- ✅ **Graceful Error Recovery** - Malformed data doesn't crash the application
- ✅ **Comprehensive Logging** - Clear error messages and processing status
- ✅ **Defensive Programming** - Null checks, boundary validation, exception handling
- ✅ **Fault Tolerance** - Continues processing despite individual record errors

### Quality Assurance:
- ✅ **Comprehensive Test Suite** - 9 JUnit 5 test methods covering all scenarios
- ✅ **Business Logic Coverage** - Tests all hour calculation rules and edge cases  
- ✅ **Polymorphism Testing** - Verifies interface implementation and runtime behavior
- ✅ **Error Condition Testing** - Validates exception handling and input validation
- ✅ **Integration Testing** - End-to-end application workflow verification

## 🔧 Technical Implementation

### Key Technical Features:
- **Resource Management**: Proper file I/O with try-with-resources pattern
- **Memory Management**: Fixed-size arrays (no ArrayList as per assignment requirements)
- **Exception Handling**: Comprehensive error handling without application crashes
- **Documentation**: Extensive JavaDoc comments throughout codebase
- **Testing**: Thorough unit tests demonstrating all functionality



