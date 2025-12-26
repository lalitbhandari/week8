package week8;

public class ElectricityBillTest {
    public static void main(String[] args) {
        // Create an ElectricityBill object
        ElectricityBill bill1 = new ElectricityBill("lalit bhandari", 150);

        // Display consumer name
        System.out.println("Consumer Name: " + bill1.getConsumerName());

        // Display units consumed
        System.out.println("Units Consumed: " + bill1.getUnitsConsumed());

        // Display calculated bill
        System.out.println("Total Bill: ₹" + bill1.calculateBill());
    }
}
