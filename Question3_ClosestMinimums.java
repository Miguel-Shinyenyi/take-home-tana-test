public class Question3_ClosestMinimums {
    
    public static int findMinDistance(int[] arr) {
        if (arr == null || arr.length < 2) {
            return -1;
        }
        
        // Find the minimum value
        int minValue = Integer.MAX_VALUE;
        for (int num : arr) {
            if (num < minValue) {
                minValue = num;
            }
        }
        
        int minDistance = Integer.MAX_VALUE;
        int lastMinIndex = -1;
        
        // Find closest minimums
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == minValue) {
                if (lastMinIndex != -1) {
                    int distance = i - lastMinIndex;
                    if (distance < minDistance) {
                        minDistance = distance;
                    }
                }
                lastMinIndex = i;
            }
        }
        
        return minDistance;
    }
    
    // Test cases
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 1, 4, 5, 2};
        System.out.println("Test 1: " + findMinDistance(arr1)); // Should print 3
        
        int[] arr2 = {5, 1, 2, 3, 4, 1, 6};
        System.out.println("Test 2: " + findMinDistance(arr2)); // Should print 5
        
        int[] arr3 = {2, 1, 3, 1, 4, 1, 5};
        System.out.println("Test 3: " + findMinDistance(arr3)); // Should print 2
        
        int[] arr4 = {1, 1};
        System.out.println("Test 4: " + findMinDistance(arr4)); // Should print 1
    }
}