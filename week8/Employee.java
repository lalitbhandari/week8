package week8;


/**
 * Write a description of class employee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// Employee.java
class Employee {
    // Private attribute
    private double basicSalary;
    
    // Constructor to initialize salary
    public Employee(double basicSalary) {
        this.basicSalary = basicSalary;
    }
    
    // Getter method for basic salary
    public double getBasicSalary() {
        return basicSalary;
    }
    
    // Method to calculate gross salary (basic salary + 20% bonus)
    public double calculateGrossSalary() {
        double bonus = basicSalary * 0.20; // 20% bonus
        double grossSalary = basicSalary + bonus;
        return grossSalary;
    }
}

