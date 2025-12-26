package week8;

// ShoppingCart.java
class ShoppingCart{
    
    // Task 1: Private attributes
    private String itemName;
    private double itemPrice;
    private int quantity;
    
    // Task 2: Constructor to initialize all attributes
    public void ShoppingCart(String itemName, double itemPrice, int quantity) {
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.quantity = quantity;
    }
    
    // Task 3: Setter for quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    // Task 3: Getter for quantity
    public int getQuantity() {
        return quantity;
    }
    
    // Task 4: Method to calculate total price
    public double calculateTotal() {
        return itemPrice * quantity;
    }
    
    // Task 5: Method to calculate discounted total price
    public double calculateDiscountedTotal(double discountPercent) {
        double total = calculateTotal();
        double discountAmount = total * (discountPercent / 100);
        return total - discountAmount;
    }
    
    // Task 6: Method to display cart details
    public void displayCart() {
        System.out.println("\n===== Shopping Cart Details =====");
        System.out.println("Item Name: " + itemName);
        System.out.println("Item Price: $" + itemPrice);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: $" + calculateTotal());
        System.out.println("=================================\n");
    }
}

