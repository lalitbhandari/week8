package week8;


/**
 * Write a description of class jj here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// HospitalTest.java
public class HospitalTest {
    public static void main(String[] args) {
        // Create first Patient object
        Patient patient1 = new Patient("John Smith", 45, 5, 150.00);
        
        // Create second Patient object
        Patient patient2 = new Patient("Maria Garcia", 62, 10, 200.00);
        
        // Display details for patient 1
        patient1.displayDetails();
        double bill1 = patient1.calculateTotalBill();
        System.out.println("Total Bill: $" + bill1);
        if (patient1.getDaysAdmitted() > 7) {
            System.out.println("(10% discount applied)");
        }
        
        // Display details for patient 2
        patient2.displayDetails();
        double bill2 = patient2.calculateTotalBill();
        System.out.println("Total Bill: $" + bill2);
        if (patient2.getDaysAdmitted() > 7) {
            System.out.println("(10% discount applied)");
        }
        
        // Demonstrate setter usage
        System.out.println("\n--- Updating Patient 1's Days Admitted ---");
        patient1.setDaysAdmitted(8);
        patient1.displayDetails();
        bill1 = patient1.calculateTotalBill();
        System.out.println("Updated Total Bill: $" + bill1);
        if (patient1.getDaysAdmitted() > 7) {
            System.out.println("(10% discount applied)");
        }
    }
}