package nl.blitz.oop.employee;

public class Employee {

    private final String name;
    private double salary;
    private EmployeeLevel level;

    public Employee(String name, double salary, EmployeeLevel level) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        if (salary < 0) {
            throw new IllegalArgumentException("Salary must be >= 0");
        }
        if (level == null) {
            throw new IllegalArgumentException("Level cannot be null");
        }
        this.name = name;
        this.salary = salary;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public EmployeeLevel getLevel() {
        return level;
    }

    public void promote() {
        if (level == EmployeeLevel.SENIOR) {
            throw new IllegalStateException("Cannot promote past SENIOR");
        }
        if (level == EmployeeLevel.MID) {
            level = EmployeeLevel.SENIOR;
        }
        else {
            level = EmployeeLevel.MID;
        }
    }

    public void raiseSalary(double percent) {
        if (percent <= 0) {
            throw new IllegalArgumentException("Percent must be > 0");
        }
        salary += salary * percent / 100;
    }

    public String printRecord() {
        return "Employee: " + name + " | Level: " + level + " | Salary: " + salary;
    }
}
