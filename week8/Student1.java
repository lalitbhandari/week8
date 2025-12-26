package week8;

public class Student1{
    public static void main(String[] args) {
        // Create an object of Student class
        Student student1 = new Student(101, "John Doe", "123 Main St, New York", 9876543210L, "ABC University");
        
        // Call the displayInfo method
        student1.displayInfo();
        
        // Demonstrating getter methods
        System.out.println("\nUsing Getter Methods:");
        System.out.println("Student ID: " + student1.getId());
        System.out.println("Name: " + student1.getName());
        
        // Demonstrating setter methods
        System.out.println("\nUpdating student information using Setter Methods:");
        student1.setAddress("789 Elm St, Chicago");
        student1.setPhoneNumber(5551234567L);
        
        // Display updated information
        student1.displayInfo();
        
        // You can create multiple students to demonstrate static variable behavior
        System.out.println("\nCreating another student:");
        Student student2 = new Student(102, "Jane Smith", "456 Oak Ave, Boston", 8765432109L, "ABC University");
        student2.displayInfo();
    }
}
