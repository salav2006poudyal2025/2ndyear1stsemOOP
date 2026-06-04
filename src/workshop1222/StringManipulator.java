package workshop1222;

public class StringManipulator {

    // a. Reverse a string
    public String reverse(String input) {
        if (input == null) return null;
        return new StringBuilder(input).reverse().toString();
    }

    // b. Convert string to uppercase
    public String toUpperCase(String input) {
        if (input == null) return null;
        return input.toUpperCase();
    }

    // c. Check if string is palindrome
    public boolean isPalindrome(String input) {
        if (input == null) return false;
        String reversed = new StringBuilder(input).reverse().toString();
        return input.equalsIgnoreCase(reversed);
    }

    // d. Count vowels in a string
    public int countVowels(String input) {
        if (input == null) return 0;

        int count = 0;
        input = input.toLowerCase();
        for (char ch : input.toCharArray()) {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }
}
