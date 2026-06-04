package workshop1222;

import java.util.HashMap;
import java.util.Map;

public class Inventory {

    private Map<String, Integer> stock = new HashMap<>();

    // Add product and quantity to inventory
    public void addProduct(String productName, int quantity) {
        stock.put(productName, quantity);
    }

    // Check if requested quantity is available
    public boolean isProductAvailable(String productName, int quantity) {
        if (!stock.containsKey(productName)) {
            return false;
        }
        return stock.get(productName) >= quantity;
    }
}
