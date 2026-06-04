package workshop1222;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class KalculatorTest {


    @Test
    public void addTest() {
        Kalculator c = new Kalculator();
        double actualOutput = c.add(2, 2);
        Assertions.assertEquals(4, actualOutput);
        Assertions.assertEquals(5,c.add(3, 2));
    }
}
