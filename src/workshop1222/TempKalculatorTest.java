package workshop1222;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TempKalculatorTest {


    @Test
    public void testCelsiusToFahrenheit() {
        TempKalculator tc = new TempKalculator();

        double result = tc.celsiusToFahrenheit(0);
        Assertions.assertEquals(32, result);

        result = tc.celsiusToFahrenheit(100);
        Assertions.assertEquals(212, result);
    }

    @Test
    public void testFahrenheitToCelsius() {
        TempKalculator tc = new TempKalculator();

        double result = tc.fahrenheitToCelsius(32);
        Assertions.assertEquals(0, result);

        result = tc.fahrenheitToCelsius(212);
        Assertions.assertEquals(100, result);
    }
}
