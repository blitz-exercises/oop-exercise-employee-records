package nl.blitz.oop.employee;

/**
 * Employee encapsulates a validated name, salary, and level.
 *
 * Rules to implement: - name: non-null, non-blank - salary: >= 0 - level: non-null - promote():
 * JUNIOR->MID->SENIOR; if already SENIOR, throw IllegalStateException - raiseSalary(percent):
 * percent must be > 0, increases salary by that percent - Getters only; no public setters -
 * printRecord(): "Employee: {name} | Level: {level} | Salary: {salary}"
 */
public class Employee {
    // TODO: keep fields private (name immutable; salary and level change only via methods)
    private final String name;
    private double salary;
    private EmployeeLevel level;

    /**
     * TODO: - Validate inputs: - name non-null/non-blank - salary >= 0 - level non-null - Throw
     * IllegalArgumentException if invalid - Otherwise assign fields
     */
    public Employee(String name, double salary, EmployeeLevel level) {
        // throw new UnsupportedOperationException("TODO: implement constructor validation and
        // assignments");
        if (name.isBlank() || name == null) {
            throw new IllegalArgumentException("name cannot be empty");
        }
        if (salary < 0) {
            throw new IllegalArgumentException("salary cannot start negative");
        }
        if (level == null) {
            throw new IllegalArgumentException("employee needs a level");
        }

        this.name = name;
        this.salary = salary;
        this.level = level;
    }

    // TODO: return employee name
    public String getName() {
        // throw new UnsupportedOperationException("TODO: implement getName()");
        return this.name;
    }

    // TODO: return current salary
    public double getSalary() {
        // throw new UnsupportedOperationException("TODO: implement getSalary()");
        return this.salary;
    }

    // TODO: return current level
    public EmployeeLevel getLevel() {
        // throw new UnsupportedOperationException("TODO: implement getLevel()");
        return this.level;
    }

    /**
     * TODO: Promote through levels in order: JUNIOR -> MID -> SENIOR If already SENIOR, throw
     * IllegalStateException
     */
    public void promote() {
        switch (level) {
            case JUNIOR -> level = EmployeeLevel.MID;
            case MID -> level = EmployeeLevel.SENIOR;
            case SENIOR -> throw new IllegalStateException("Already Senior, cannot promote");
        }
    }

    /**
     * TODO: Increase salary by a positive percentage. Example: raiseSalary(10) increases salary by
     * 10%. - percent must be > 0; otherwise throw IllegalArgumentException
     */
    public void raiseSalary(double percent) {
        // throw new UnsupportedOperationException("TODO: implement raiseSalary(double)");
        if (percent <= 0) {
            throw new IllegalArgumentException("percentage must be above 0");
        }
        this.salary *= (1 + percent / 100);
    }

    /**
     * TODO: Return a single-line summary: "Employee: {name} | Level: {level} | Salary: {salary}"
     */
    public String printRecord() {
        // throw new UnsupportedOperationException("TODO: implement printRecord()");
        return "Employee: " + this.name + " | Level: " + this.level + " | Salary: " + this.salary;
    }
}

