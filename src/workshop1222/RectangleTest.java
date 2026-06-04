package workshop1222;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class RectangleTest {

    @Test
    void testArea() {
        Rectangle rect = new Rectangle(5, 4);
        assertEquals(20, rect.area());
    }

    @Test
    void testPerimeter() {
        Rectangle rect = new Rectangle(5, 4);
        assertEquals(18, rect.perimeter());
    }

    @Test
    void testZeroDimensions() {
        Rectangle rect = new Rectangle(0, 4);
        assertEquals(0, rect.area());
        assertEquals(8, rect.perimeter());
    }
}
