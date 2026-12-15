import java.util.HashMap;
import java.util.Map;

class Product {
    private int productId;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.productId = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public void updatePrice(double newPrice) {
        if (newPrice >= 0) price = newPrice;
        else System.out.println("Price cannot be negative.");
    }

    public void display() {
        System.out.println("ID: " + productId + ", Name: " + name
                + ", Price: " + price + ", Quantity: " + quantity);
    }
}

class Catalogue {
    private HashMap<Integer, Product> products = new HashMap<>();

    public void addProduct(int id, Product product) {
        if (products.containsKey(id)) {
            System.out.println("Product ID already exists.");
        } else {
            products.put(id, product);
            System.out.println("Product added.");
        }
    }

    public void searchProduct(int id) {
        Product product = products.get(id);
        if (product == null) System.out.println("Product not found.");
        else product.display();
    }

    public void updateProductPrice(int id, double price) {
        Product product = products.get(id);
        if (product == null) System.out.println("Product not found.");
        else product.updatePrice(price);
    }

    public void removeProduct(int id) {
        if (products.remove(id) == null) System.out.println("Product not found.");
        else System.out.println("Product removed.");
    }

    public void displayAllProducts() {
        for (Map.Entry<Integer, Product> entry : products.entrySet()) {
            entry.getValue().display();
        }
    }
}

public class ProductCatalogueHashMap {
    public static void main(String[] args) {
        Catalogue catalogue = new Catalogue();

        catalogue.addProduct(101, new Product(101, "Keyboard", 800, 10));
        catalogue.addProduct(102, new Product(102, "Mouse", 500, 20));
        catalogue.addProduct(101, new Product(101, "Duplicate", 100, 1));

        System.out.println("\\nSearch product 102:");
        catalogue.searchProduct(102);

        catalogue.updateProductPrice(102, 550);
        catalogue.removeProduct(101);

        System.out.println("\\nAll Products:");
        catalogue.displayAllProducts();
    }
}
