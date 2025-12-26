package week8;

public class ElectricityBill {
    // Private attributes
    private String consumerName;
    private int unitsConsumed;

    // Constructor to initialize values
    public ElectricityBill(String consumerName, int unitsConsumed) {
        this.consumerName = consumerName;
        this.unitsConsumed = unitsConsumed;
    }

    // Getter and Setter for unitsConsumed
    public int getUnitsConsumed() {
        return unitsConsumed;
    }

    public void setUnitsConsumed(int unitsConsumed) {
        if (unitsConsumed >= 0) {
            this.unitsConsumed = unitsConsumed;
        } else {
            System.out.println("Units consumed cannot be negative.");
        }
    }

    // Method to calculate electricity bill
    public double calculateBill() {
        double bill = 0.0;
        if (unitsConsumed <= 100) {
            bill = unitsConsumed * 5; // ₹5 per unit for first 100 units
        } else {
            bill = 100 * 5 + (unitsConsumed - 100) * 8; // ₹8 per unit for remaining units
        }
        return bill;
    }

    // Getter for consumer name (optional)
    public String getConsumerName() {
        return consumerName;
    }
}
