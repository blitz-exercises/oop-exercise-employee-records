package nl.blitz.oop.employee;

import java.util.ArrayList;
import java.util.List;

/**
 * Demo should:
 * - Create multiple Employee instances with valid data
 * - Promote at least one employee (possibly twice)
 * - Raise salary for at least one employee with a positive percent
 * - Print each record via printRecord()
 */
public class Demo {
    public static void main(String[] args) {
        // throw new UnsupportedOperationException("TODO: implement demo workflow using Employee API");
        Employee employee1 = new Employee("Charles", 50, EmployeeLevel.JUNIOR);
        Employee employee2 = new Employee("John", 50, EmployeeLevel.MID);
        Employee employee3 = new Employee("Charles", 50, EmployeeLevel.SENIOR);

        System.out.println(employee2.getName() + "'s level: " + employee2.getLevel());
        employee2.promote();
        System.out.println(employee2.getName() + "'s level: " + employee2.getLevel());

        System.out.println(employee1.getName() + "'s salary: " + employee1.getSalary());
        employee1.raiseSalary(50);
        System.out.println(employee1.getName() + "'s salary: " + employee1.getSalary());

        System.out.println(employee1.printRecord());
        System.out.println(employee2.printRecord());
        System.out.println(employee3.printRecord());
    }
}

