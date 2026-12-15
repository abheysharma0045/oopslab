import java.util.HashMap;
import java.util.Map;

class Product {
    private int productId;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        productId = id;
        this.name = name;
        this.price = price;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
}

class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getAmount() { return product.getPrice() * quantity; }
}

class ShoppingCart {
    private HashMap<Integer, CartItem> items = new HashMap<>();

    public void addProduct(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be positive.");
            return;
        }

        int id = product.getProductId();
        if (items.containsKey(id)) {
            CartItem item = items.get(id);
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            items.put(id, new CartItem(product, quantity));
        }
    }

    public void updateQuantity(int productId, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be positive.");
        } else if (!items.containsKey(productId)) {
            System.out.println("Product not found in cart.");
        } else {
            items.get(productId).setQuantity(quantity);
        }
    }

    public void removeProduct(int productId) {
        if (items.remove(productId) == null) {
            System.out.println("Product not found in cart.");
        }
    }

    public double calculateSubtotal() {
        double subtotal = 0;
        for (CartItem item : items.values()) subtotal += item.getAmount();
        return subtotal;
    }

    public double calculateDiscount() {
        double subtotal = calculateSubtotal();
        if (subtotal >= 5000) return subtotal * 0.10;
        if (subtotal >= 1000) return subtotal * 0.05;
        return 0;
    }

    public void displayCart() {
        System.out.printf("%-18s %-10s %-12s%n", "Product", "Quantity", "Amount");
        for (Map.Entry<Integer, CartItem> entry : items.entrySet()) {
            CartItem item = entry.getValue();
            System.out.printf("%-18s %-10d %-12.2f%n",
                    item.getProduct().getName(), item.getQuantity(), item.getAmount());
        }

        double subtotal = calculateSubtotal();
        double discount = calculateDiscount();
        System.out.println("------------------------------------------");
        System.out.printf("Subtotal: %.2f%n", subtotal);
        System.out.printf("Discount: %.2f%n", discount);
        System.out.printf("Final Amount: %.2f%n", subtotal - discount);
    }
}

public class ECommerceShoppingCart {
    public static void main(String[] args) {
        Product keyboard = new Product(101, "Keyboard", 800);
        Product mouse = new Product(102, "Mouse", 700);

        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(keyboard, 2);
        cart.addProduct(mouse, 1);
        cart.addProduct(mouse, 0); // invalid quantity

        cart.displayCart();
    }
}
