import java.util.*;

public class Question2_firstUniqueProduct {
    
    public static String firstUniqueProduct(String[] products) {
        Map<String, Integer> frequencyMap = new LinkedHashMap<>();
        
        // Count frequency while maintaining insertion order
        for (String product : products) {
            frequencyMap.put(product, frequencyMap.getOrDefault(product, 0) + 1);
        }
        
        // Find first product with frequency 1
        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        
        return null;
    }
    
    // Test cases
    public static void main(String[] args) {
        String[] products1 = {"Apple", "Computer", "Apple", "Bag"};
        System.out.println("Test 1: " + firstUniqueProduct(products1)); // Should print "Computer"
        
        String[] products2 = {"A", "A", "B", "B", "C"};
        System.out.println("Test 2: " + firstUniqueProduct(products2)); // Should print "C"
        
        String[] products3 = {"A", "A", "B", "B"};
        System.out.println("Test 3: " + firstUniqueProduct(products3)); // Should print null
        
        String[] products4 = {"Single"};
        System.out.println("Test 4: " + firstUniqueProduct(products4)); // Should print "Single"
    }
}