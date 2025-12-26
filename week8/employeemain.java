package week8;


/**
 * Write a description of class employeemain here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class employeemain {
    public static void main(String[] args) {
        // Create an Employee object with basic salary
        Employee employee = new Employee(50000.0);
        
        // Get and print basic salary
        System.out.println("Basic Salary: $" + employee.getBasicSalary());
        
        // Calculate and print gross salary
        System.out.println("Gross Salary: $" + employee.calculateGrossSalary());
        
        // Example with another employee
        System.out.println("\n--- Another Employee ---");
        Employee employee2 = new Employee(75000.0);
        System.out.println("Basic Salary: $" + employee2.getBasicSalary());
        System.out.println("Gross Salary: $" + employee2.calculateGrossSalary());
    }
}