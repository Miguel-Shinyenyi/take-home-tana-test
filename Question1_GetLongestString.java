import java.util.*;

public class Question1_GetLongestString {
    
    public static String getLongestString(List<Character> characters, String[] strings) {
        String longestValid = "";
        Set<Character> validChars = new HashSet<>(characters);
        
        for (String str : strings) {
            // Check if string is valid
            if (isValidString(str, validChars)) {
                // Update longest valid string if current is longer
                if (str.length() > longestValid.length()) {
                    longestValid = str;
                }
            }
        }
        
        return longestValid.isEmpty() ? null : longestValid;
    }
    
    private static boolean isValidString(String str, Set<Character> validChars) {
        // Check for consecutive identical characters
        for (int i = 0; i < str.length() - 1; i++) {
            if (str.charAt(i) == str.charAt(i + 1)) {
                return false;
            }
        }
        
        // Check all characters are valid
        for (char c : str.toCharArray()) {
            if (!validChars.contains(c)) {
                return false;
            }
        }
        
        return true;
    }
    
    // Test cases
    public static void main(String[] args) {
        List<Character> characters = Arrays.asList('A', 'B', 'C', 'D');
        String[] strings = {"AABCDA", "ABCDZADC", "ABCDBCA", "ABCDABDCA"};
        
        String result = getLongestString(characters, strings);
        System.out.println("Longest valid string: " + result); // Should print "ABCDABDCA"
        
        String[] test2 = {"AB", "CD", "EF"};
        List<Character> chars2 = Arrays.asList('A', 'B', 'C', 'D');
        System.out.println("Test 2: " + getLongestString(chars2, test2)); // Should print "CD" or "AB"
        
        String[] test3 = {"AA", "BB", "CC"};
        System.out.println("Test 3: " + getLongestString(chars2, test3)); // Should print null
    }
}