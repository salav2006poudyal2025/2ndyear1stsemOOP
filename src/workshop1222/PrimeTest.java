package workshop1222;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PrimeTest {

    @Test
    void testPrimeNumber() {
        assertTrue(Prime.isPrime(7));
    }

    @Test
    void testNonPrimeNumber() {
        assertFalse(Prime.isPrime(10));
    }

    @Test
    void testEdgeCases() {
        assertFalse(Prime.isPrime(1));
        assertFalse(Prime.isPrime(0));
        assertFalse(Prime.isPrime(-5));
    }
}
