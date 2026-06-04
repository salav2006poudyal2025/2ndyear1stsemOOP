package workshop1222;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest {

    private Inventory inventory;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        inventory.addProduct("Laptop", 10);
        inventory.addProduct("Mouse", 25);
    }

    @Test
    void testProductAvailableWhenSufficientStock() {
        assertTrue(inventory.isProductAvailable("Laptop", 5));
    }

    @Test
    void testProductNotAvailableWhenInsufficientStock() {
        assertFalse(inventory.isProductAvailable("Laptop", 15));
    }

    @Test
    void testProductNotAvailableWhenProductDoesNotExist() {
        assertFalse(inventory.isProductAvailable("Keyboard", 1));
    }

    @Test
    void testExactQuantityAvailable() {
        assertTrue(inventory.isProductAvailable("Mouse", 25));
    }
}
