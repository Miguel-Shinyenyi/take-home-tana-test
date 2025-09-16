# Tufin Developer Technical Assessment Solutions

**Programming Language:** Java 17

## How to Run the Code

1. Compile each Java file:
   ```bash
   javac Question1_GetLongestString.java
   javac Question2_firstUniqueProduct.java
   javac Question3_ClosestMinimums.java
   javac Question4_MostCommonStrings.java
   javac Question5_RotateList.java

2. Run Each program
    ```bash
    java Question1_GetLongestString
    java Question2_firstUniqueProduct
    java Question3_ClosestMinimums
    java Question4_MostCommonStrings
    java Question5_RotateList

## Solution Approaches

# Question 1: Get Longest String
    - Creates a set of valid characters for quick lookup
    - Checks each string for consecutive identical characters and invalid characters
    - Returns the longest valid string

# Question 2: First Unique Product
    - Uses LinkedHashMap to maintain insertion order while counting frequencies
    - Returns the first product with frequency 1

# Question 3: Closest Minimums
    - Finds the minimum value in the array
    - Tracks indices of minimum values and calculates minimum distance

# Question 4: Most Common Strings
    - Counts word frequencies using HashMap
    - Sorts by frequency descending, then alphabetically ascending
    - Returns top 3 words sorted alphabetically

# Question 5: Rotate List
    - Calculates effective rotation (n % length)
    - Finds new head and tail positions
    - Reconnects nodes to rotate the list
