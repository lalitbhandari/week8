package week8;

public class studentmain {
    // Private attributes
    private int id;
    private String name;
    private String address;
    private long phoneNumber;
    private static String collegeName;
    
    // Parameterized constructor to initialize all values
    public Student(int id, String name, String address, long phoneNumber) {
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
   }
     
