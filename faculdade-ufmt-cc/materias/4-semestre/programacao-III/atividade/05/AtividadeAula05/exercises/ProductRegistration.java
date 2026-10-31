package exercises;

public class ProductRegistration {

    public void registerProduct(String name, double price, int quantity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Product name cannot be null or empty.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Error: Product price cannot be negative.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Error: Product quantity cannot be negative.");
        }

        System.out.println("Product registered successfully: " + name + ", Price: $" + price + ", Quantity: " + quantity);
    }
}