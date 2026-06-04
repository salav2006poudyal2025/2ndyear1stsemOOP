package workshop1222;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class NumberUtilsTest {

    @Test
    public void testGetEvenNumbers() {
        NumberUtils utils = new NumberUtils();

        int[] input = {1, 2, 3, 4, 5, 6};
        
        List<Integer> expectedOutput = Arrays.asList(2, 4, 6);

        List<Integer> actualOutput = utils.getEvenNumbers(input);

        Assertions.assertEquals(expectedOutput, actualOutput);
        
    }
}
