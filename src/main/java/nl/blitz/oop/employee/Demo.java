package nl.blitz.oop.employee;

public class Demo {
    public static void main(String[] args) {
        Employee e1 = new Employee("John", 2550, EmployeeLevel.JUNIOR);
        Employee e2 = new Employee("Jane", 3200, EmployeeLevel.MID);
        Employee e3 = new Employee("Dimitri", 4570, EmployeeLevel.SENIOR);

        e1.promote();
        e2.raiseSalary(10);
        e3.raiseSalary(15);

        System.out.println(e1.printRecord());
        System.out.println(e2.printRecord());
        System.out.println(e3.printRecord());
    }
}

