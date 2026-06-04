package workshop1222;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    @Test
    void testProductAssertions() {
        Product product = new Product("Laptop", 500.0, 2);

        assertAll("Product Validation",
            () -> assertNotNull(product.getName(), "Product name should not be null"),
            () -> assertTrue(product.getPrice() > 0, "Price should be positive"),
            () -> assertTrue(product.isAffordable(1000.0), "Product should be affordable within budget"),
            () -> assertFalse(product.isAffordable(800.0), "Product should not be affordable within budget")

        );
    }
}
