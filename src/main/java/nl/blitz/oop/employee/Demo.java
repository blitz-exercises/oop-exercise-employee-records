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
        Employee e1 = new Employee("Anne", 3000, EmployeeLevel.JUNIOR);
        Employee e2 = new Employee("Max", 4000, EmployeeLevel.MID);
        Employee e3 = new Employee("Kate", 5000, EmployeeLevel.SENIOR);


        e1.promote();
        e1.promote();

        e1.raiseSalary(30);
        e3.raiseSalary(10);

        e1.printRecord();
        System.out.println(e1.printRecord());
        e2.printRecord();
        System.out.println(e2.printRecord());
        e3.printRecord();
        System.out.println(e3.printRecord());

    }
}

