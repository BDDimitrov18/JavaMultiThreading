import java.util.HashMap;
import java.util.Map;

public class Buyer implements Runnable {
    private String name;
    private Store store;
    private Map<String, Integer> cart = new HashMap<>();

    public Buyer(String name, Store store) {
        this.name = name;
        this.store = store;
    }

    public void addToCart(String productName, int quantity) {
        cart.put(productName, quantity);
    }

    @Override
    public void run() {
        System.out.println(name + " started shopping...");

        for (Map.Entry<String, Integer> item : cart.entrySet()) {
            String productName = item.getKey();
            int quantity = item.getValue();

            boolean success = store.sellProduct(productName, quantity);
            if (success) {
                System.out.println(name + " bought " + quantity + " " + productName);
            } else {
                System.out.println(name + " could not buy " + quantity + " " + productName + " (not enough stock)");
            }
        }

        System.out.println(name + " finished shopping.");
    }
}
