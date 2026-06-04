package workshop1222;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ShapeTest {

    @Test
    void testShapeArea() {
        Shape shape = new Shape();
        assertEquals(0, shape.area());
    }

    @Test
    void testCircleArea() {
        Circle circle = new Circle(7);
        assertEquals(Math.PI * 7 * 7, circle.area(), 0.001);
    }

    @Test
    void testRectangleArea() {
        Rectangle rectangle = new Rectangle(5, 4);
        assertEquals(20, rectangle.area());
    }
}
