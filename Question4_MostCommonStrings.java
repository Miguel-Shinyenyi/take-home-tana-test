import java.util.*;
import java.util.stream.Collectors;

public class Question4_MostCommonStrings {
    
    public static List<String> getThreeMostCommon(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        // Split sentence into words
        String[] words = sentence.toLowerCase().split("\\s+");
        
        // Count word frequencies
        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String word : words) {
            frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
        }
        
        // Sort by frequency descending, then alphabetically ascending
        List<Map.Entry<String, Integer>> sortedEntries = frequencyMap.entrySet()
                .stream()
                .sorted((a, b) -> {
                    int freqCompare = b.getValue().compareTo(a.getValue());
                    return freqCompare != 0 ? freqCompare : a.getKey().compareTo(b.getKey());
                })
                .collect(Collectors.toList());
        
        // Get top 3 and sort alphabetically
        List<String> result = sortedEntries.stream()
                .limit(3)
                .map(Map.Entry::getKey)
                .sorted()
                .collect(Collectors.toList());
        
        return result;
    }
    
    // Test cases
    public static void main(String[] args) {
        String input = "hi there care to discuss algorithm basis or how to solve algorithm or";
        List<String> result = getThreeMostCommon(input);
        System.out.println("Test 1: " + result); // Should print [algorithm, or, to]
        
        String test2 = "a a a b b b b b c c d";
        System.out.println("Test 2: " + getThreeMostCommon(test2)); // Should print [a, b, c]
        
        String test3 = "single";
        System.out.println("Test 3: " + getThreeMostCommon(test3)); // Should print [single]
        
        String test4 = "a b c d e f";
        System.out.println("Test 4: " + getThreeMostCommon(test4)); // Should print [a, b, c] (alphabetical order)
    }
}