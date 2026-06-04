package tutorial1219;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @Test
    public void addTest() {
        Calculator c = new Calculator();
        double actualOutput = c.add(2, 2);
        Assertions.assertEquals(4, actualOutput);
        Assertions.assertEquals(5,c.add(3, 2));
    }

    @Test
    public void subtractTest() {
        Calculator c = new Calculator();
        double actualOutput = c.subtract(5, 3);
        Assertions.assertEquals(2, actualOutput);
    }

    @Test
    public void multiplyTest() {
        Calculator c = new Calculator();
        double actualOutput = c.multiply(3, 4);
        Assertions.assertEquals(12, actualOutput);
    }
    
    @Test
    public void DivisionTest() {
         Calculator c = new Calculator();
         double actualOutput = c.division(2, 4);
         Assertions.assertEquals(2, actualOutput);
    }
}
