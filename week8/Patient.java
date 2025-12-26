package week8;


// Patient.java
class Patient {
    // Private attributes
    private String patientName;
    private int age;
    private int daysAdmitted;
    private double dailyCharge;
    
    // Parameterized constructor to initialize all attributes
    public Patient(String patientName, int age, int daysAdmitted, double dailyCharge) {
        this.patientName = patientName;
        this.age = age;
        this.daysAdmitted = daysAdmitted;
        this.dailyCharge = dailyCharge;
    }
    
    // Setter for daysAdmitted
    public void setDaysAdmitted(int daysAdmitted) {
        this.daysAdmitted = daysAdmitted;
    }
    
    // Getter for daysAdmitted
    public int getDaysAdmitted() {
        return daysAdmitted;
    }
    
    // Method to calculate total hospital bill
    public double calculateTotalBill() {
        double totalBill = daysAdmitted * dailyCharge;
        
        // Apply 10% discount if days admitted is greater than 7
        if (daysAdmitted > 7) {
            totalBill = totalBill * 0.90; // 10% discount
        }
        
        return totalBill;
    }
    
    // Method to display patient details
    public void displayDetails() {
        System.out.println("\n========== Patient Details ==========");
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Days Admitted: " + daysAdmitted);
        System.out.println("Daily Charge: $" + dailyCharge);
        System.out.println("=====================================");
    }
}

