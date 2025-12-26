package week8;


/**
 * Write a description of class shoopinmain here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
// ShoppingApp.java
public class ShoppingApp {
    public static void main(String[] args) {
        // Task 7: Create object and demonstrate all operations
        
        // Creating a shopping cart object
        ShoppingCart cart = new ShoppingCart();
        
        // Display initial cart details
        System.out.println("Initial Cart:");
        cart.displayCart();
        
        // Calculate and display total
        System.out.println("Total Price: $" + cart.calculateTotal());
        
        // Apply festival discount of 15%
        double discountPercent = 15.0;
        double discountedPrice = cart.calculateDiscountedTotal(discountPercent);
        System.out.println("After " + discountPercent + "% Festival Discount: $" + discountedPrice);
        
        // Update quantity using setter
        System.out.println("\nUpdating quantity to 5...");
        cart.setQuantity(5);
        
        // Get quantity using getter
        System.out.println("Current Quantity: " + cart.getQuantity());
        
        // Display updated cart
        System.out.println("\nUpdated Cart:");
        cart.displayCart();
        
        // Calculate new total and discounted total
        System.out.println("New Total Price: $" + cart.calculateTotal());
        System.out.println("After " + discountPercent + "% Festival Discount: $" + 
                           cart.calculateDiscountedTotal(discountPercent));
    }
}
