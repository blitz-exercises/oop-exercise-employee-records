# OOP Exercise - Employee Records

## Story

Blitz Consulting wants a tiny HR helper to keep employee data clean. Names must be valid, salaries must 
never go negative, and job level changes must follow rules (you can't "skip" levels or promote past the top). 
HR needs a simple module to create employees, promote them safely, adjust salary with validation, and print a 
single-line summary for reports.

## Requirements

Build an `Employee` class with:

- **Private fields**: `name`, `salary`, `level`
- **Validating constructor**: Ensures name is non-null/non-blank, salary >= 0, level is non-null
- **EmployeeLevel enum**: `JUNIOR`, `MID`, `SENIOR`
- **Methods**:
  - `promote()`: Moves JUNIOR → MID → SENIOR; promoting SENIOR should fail with `IllegalStateException`
  - `raiseSalary(double percent)`: Increases salary by a positive percent; throws `IllegalArgumentException` if percent <= 0
  - Read-only getters: `getName()`, `getSalary()`, `getLevel()`
  - No public setters
  - `printRecord()`: Returns formatted string: `"Employee: {name} | Level: {level} | Salary: {salary}"`

## Implementation Tasks

### EmployeeLevel.java
- Create enum with values: `JUNIOR`, `MID`, `SENIOR`

### Employee.java
- Implement private fields (`name` should be final/immutable)
- Implement validating constructor with proper exception handling
- Implement getters for all fields
- Implement `promote()` method with level progression logic
- Implement `raiseSalary(double)` with validation
- Implement `printRecord()` formatting method

### Demo.java
- Create multiple Employee instances
- Demonstrate promotions (at least one employee promoted twice)
- Demonstrate salary raises
- Print all employee records

## Learning Objectives

- Encapsulation: Private fields with controlled access
- Validation: Constructor and method-level validation
- Enums: Using enums for type-safe constants
- Exception handling: Appropriate exceptions for invalid operations
- Immutability: Making name field immutable
- Business logic: Enforcing promotion rules and salary constraints

## Building and Running

### Prerequisites
- Java 21 or higher
- Maven 3.6+

### Build
```bash
mvn clean compile
```

### Run Demo
```bash
mvn exec:java -Dexec.mainClass="nl.blitz.oop.employee.Demo"
```

### Run Tests
```bash
mvn test
```

## Project Structure

```
.
├── pom.xml
├── README.md
├── .gitignore
├── .coderabbit.yaml
└── src/
    └── main/
        └── java/
            └── nl/
                └── blitz/
                    └── oop/
                        └── employee/
                            ├── EmployeeLevel.java
                            ├── Employee.java
                            └── Demo.java
```

