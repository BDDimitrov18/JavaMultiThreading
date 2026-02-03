import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        // Create store with products
        Store store = new Store();
        store.addProduct("Milk", 50);
        store.addProduct("Bread", 40);
        store.addProduct("Eggs", 100);
        store.addProduct("Cheese", 30);
        store.addProduct("Butter", 25);

        System.out.println("Initial inventory:");
        store.printInventory();

        // Create 10 buyers with shopping carts
        Buyer[] buyers = new Buyer[10];
        for (int i = 0; i < 10; i++) {
            buyers[i] = new Buyer("Buyer " + (i + 1), store);
            // Add items to cart
            buyers[i].addToCart("Milk", 2);
            buyers[i].addToCart("Bread", 1);
            buyers[i].addToCart("Eggs", 3);
            buyers[i].addToCart("Cheese", 1);
            buyers[i].addToCart("Butter", 1);
        }

        // Create thread pool with 4 threads
        ExecutorService executor = Executors.newFixedThreadPool(4);

        System.out.println("\nStarting purchases with 4 threads for 10 buyers...\n");

        // Submit all buyer tasks
        for (Buyer buyer : buyers) {
            executor.submit(buyer);
        }

        // Shutdown executor and wait for completion
        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Show final inventory
        System.out.println("\nAll buyers finished!");
        System.out.println("Final inventory:");
        store.printInventory();
    }
}
