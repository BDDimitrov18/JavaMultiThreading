import java.util.HashMap;
import java.util.Map;

public class Store {
    private Map<String, Product> products = new HashMap<>();

    public void addProduct(String name, int quantity) {
        products.put(name, new Product(name, quantity));
    }

    public synchronized boolean sellProduct(String productName, int quantity) {
        Product product = products.get(productName);
        if (product != null) {
            return product.reduceQuantity(quantity);
        }
        return false;
    }

    public void printInventory() {
        System.out.println("\n=== Store Inventory ===");
        for (Product product : products.values()) {
            System.out.println(product.getName() + ": " + product.getQuantity());
        }
        System.out.println("=======================");
    }
}
