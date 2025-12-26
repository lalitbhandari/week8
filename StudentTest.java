// Student.java
class Student {
    // Private attributes
    private int id;
    private String name;
    private String address;
    private long phoneNumber;
    private static String collegeName;
    
    // Parameterized constructor to initialize all values
    public Student(int id, String name, String address, long phoneNumber, String collegeName) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        Student.collegeName = collegeName;
    }
    
    // Getter and Setter methods
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public long getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public static String getCollegeName() {
        return collegeName;
    }
    
    public static void setCollegeName(String collegeName) {
        Student.collegeName = collegeName;
    }
    
    // Method to display student details
    public void displayInfo() {
        System.out.println("===== Student Information =====");
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("College Name: " + collegeName);
        System.out.println("==============================");
    }
}

// StudentTest.java
class StudentTest {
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