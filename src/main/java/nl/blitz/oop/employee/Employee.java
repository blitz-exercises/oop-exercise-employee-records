package nl.blitz.oop.employee;

/**
 * Employee encapsulates a validated name, salary, and level.
 *
 * Rules to implement:
 * - name: non-null, non-blank
 * - salary: >= 0
 * - level: non-null
 * - promote(): JUNIOR->MID->SENIOR; if already SENIOR, throw IllegalStateException
 * - raiseSalary(percent): percent must be > 0, increases salary by that percent
 * - Getters only; no public setters
 * - printRecord(): "Employee: {name} | Level: {level} | Salary: {salary}"
 */
public class Employee {
    // TODO: keep fields private (name immutable; salary and level change only via methods)
    private final String name;
    private double salary;
    private EmployeeLevel level;

    /**
     * TODO:
     * - Validate inputs:
     *   - name non-null/non-blank
     *   - salary >= 0
     *   - level non-null
     * - Throw IllegalArgumentException if invalid
     * - Otherwise assign fields
     */
    public Employee(String name, double salary, EmployeeLevel level) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        if(salary < 0){
            throw new IllegalArgumentException("Salary must be a positive number.");
        }

        if(level == null){
            throw new IllegalArgumentException("Level cannot be null.");
        }

        this.name = name;
        this.salary = salary;
        this.level = level;
    }

    // TODO: return employee name
    public String getName() {
        return name;
    }

    // TODO: return current salary
    public double getSalary() {
        return salary;
    }

    // TODO: return current level
    public EmployeeLevel getLevel() {
        return level;
    }

    /**
     * TODO:
     * Promote through levels in order:
     * JUNIOR -> MID -> SENIOR
     * If already SENIOR, throw IllegalStateException
     */
    public void promote() {
        switch (level) {
            case JUNIOR:
                level = EmployeeLevel.MID;
                break;
            case MID:
                level = EmployeeLevel.SENIOR;
                break;
            case SENIOR:
                throw new IllegalStateException("SENIOR is the highest level.");
        }
    }

    /**
     * TODO:
     * Increase salary by a positive percentage.
     * Example: raiseSalary(10) increases salary by 10%.
     * - percent must be > 0; otherwise throw IllegalArgumentException
     */
    public void raiseSalary(double percent) {
        if(percent <= 0){
            throw new IllegalArgumentException("Percent must be a positive number.");
        }

        salary += salary * (percent / 100);
    }

    /**
     * TODO:
     * Return a single-line summary:
     * "Employee: {name} | Level: {level} | Salary: {salary}"
     */
    public String printRecord() {
        return "Employee: " + name + " | Level: " + level + " | Salary: " + salary;
    }
}

