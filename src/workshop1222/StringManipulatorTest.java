package workshop1222;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class StringManipulatorTest {

    @Test
    public void testAllStringManipulatorMethods() {
        StringManipulator sm = new StringManipulator();
        String testString = "level";

        assertAll("StringManipulator Tests",
            // Test reverse
            () -> assertEquals("level", sm.reverse(testString)),
            
            // Test toUpperCase
            () -> assertEquals("LEVEL", sm.toUpperCase(testString)),
            
            // Test isPalindrome
            () -> assertTrue(sm.isPalindrome(testString)),
            
            // Test countVowels
            () -> assertEquals(2, sm.countVowels(testString))
        );
    }
}
