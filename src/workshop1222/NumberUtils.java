package workshop1222;

import java.util.ArrayList;
import java.util.List;

public class NumberUtils {

    public List<Integer> getEvenNumbers(int[] numbers) {
        List<Integer> evenNumbers = new ArrayList<>();

        for (int num : numbers) {
            if (num % 2 == 0) {
                evenNumbers.add(num);
            }
        }
        
        return evenNumbers;
    }
}
