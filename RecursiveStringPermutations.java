import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Scanner;


public class RecursiveStringPermutations {
    
    private long recursiveOperations = 0;
    private long iterativeOperations = 0;
    

    public List<String> generatePermutations(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        recursiveOperations = 0;
        List<String> result = new ArrayList<>();
        
        // Base case: empty string
        if (str.isEmpty()) {
            result.add("");
            return result;
        }
        
        // Start recursive permutation generation
        generatePermutationsHelper(str.toCharArray(), 0, result);
        return result;
    }
    

    private void generatePermutationsHelper(char[] chars, int currentIndex, List<String> result) {
        recursiveOperations++;
        
        // Base case: reached end of string
        if (currentIndex == chars.length - 1) {
            result.add(new String(chars));
            return;
        }
        
        // Recursive case: swap and recurse
        for (int i = currentIndex; i < chars.length; i++) {
            // Swap characters
            swap(chars, currentIndex, i);
            
            // Recurse with next position
            generatePermutationsHelper(chars, currentIndex + 1, result);
            
            // Backtrack: restore original order
            swap(chars, currentIndex, i);
        }
    }
    

    public List<String> generateUniquePermutations(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        recursiveOperations = 0;
        Set<String> resultSet = new HashSet<>();
        
        // Base case: empty string
        if (str.isEmpty()) {
            resultSet.add("");
            return new ArrayList<>(resultSet);
        }
        
        // Generate permutations and use Set to filter duplicates
        generateUniquePermutationsHelper(str.toCharArray(), 0, resultSet);
        return new ArrayList<>(resultSet);
    }
    

    private void generateUniquePermutationsHelper(char[] chars, int currentIndex, Set<String> result) {
        recursiveOperations++;
        
        // Base case
        if (currentIndex == chars.length - 1) {
            result.add(new String(chars));
            return;
        }
        
        // Use a set to track which characters we've already used at this position
        Set<Character> used = new HashSet<>();
        
        for (int i = currentIndex; i < chars.length; i++) {
            // Skip if we've already used this character at this position
            if (used.contains(chars[i])) {
                continue;
            }
            used.add(chars[i]);
            
            swap(chars, currentIndex, i);
            generateUniquePermutationsHelper(chars, currentIndex + 1, result);
            swap(chars, currentIndex, i);
        }
    }
    

    public List<String> generatePermutationsIterative(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        iterativeOperations = 0;
        List<String> result = new ArrayList<>();
        
        if (str.isEmpty()) {
            result.add("");
            return result;
        }
        
        char[] chars = str.toCharArray();
        int n = chars.length;
        
        // Array to store state for Heap's algorithm
        int[] c = new int[n];
        
        // Add initial permutation
        result.add(new String(chars));
        iterativeOperations++;
        
        int i = 0;
        while (i < n) {
            if (c[i] < i) {
                // Swap based on whether i is even or odd
                if (i % 2 == 0) {
                    swap(chars, 0, i);
                } else {
                    swap(chars, c[i], i);
                }
                
                result.add(new String(chars));
                iterativeOperations++;
                
                c[i]++;
                i = 0;
            } else {
                c[i] = 0;
                i++;
            }
        }
        
        return result;
    }
    

    public List<String> generateUniquePermutationsIterative(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        // Generate all permutations then filter for uniqueness
        List<String> allPermutations = generatePermutationsIterative(str);
        Set<String> uniqueSet = new HashSet<>(allPermutations);
        return new ArrayList<>(uniqueSet);
    }
    
    /**
     * Utility method to swap two characters in an array
     * 
     * @param chars the character array
     * @param i first index
     * @param j second index
     */
    private void swap(char[] chars, int i, int j) {
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
    }
    
    /**
     * Gets the number of operations performed in the last recursive call
     * 
     * @return operation count
     */
    public long getRecursiveOperations() {
        return recursiveOperations;
    }
    
    /**
     * Gets the number of operations performed in the last iterative call
     * 
     * @return operation count
     */
    public long getIterativeOperations() {
        return iterativeOperations;
    }
    
    /**
     * Compares performance of recursive vs iterative approaches
     * 
     * @param str the string to test with
     */
    public void comparePerformance(String str) {
        System.out.println("\n=== Performance Comparison for: \"" + str + "\" ===");
        System.out.println("String length: " + str.length());
        
        // Test recursive approach
        long startTime = System.nanoTime();
        List<String> recursiveResult = generatePermutations(str);
        long recursiveTime = System.nanoTime() - startTime;
        
        // Test iterative approach
        startTime = System.nanoTime();
        List<String> iterativeResult = generatePermutationsIterative(str);
        long iterativeTime = System.nanoTime() - startTime;
        
        System.out.println("\nRecursive Approach:");
        System.out.println("  Time: " + recursiveTime / 1_000_000.0 + " ms");
        System.out.println("  Operations: " + recursiveOperations);
        System.out.println("  Permutations: " + recursiveResult.size());
        
        System.out.println("\nIterative Approach:");
        System.out.println("  Time: " + iterativeTime / 1_000_000.0 + " ms");
        System.out.println("  Operations: " + iterativeOperations);
        System.out.println("  Permutations: " + iterativeResult.size());
        
        System.out.println("\nSpeed Comparison:");
        if (recursiveTime < iterativeTime) {
            System.out.println("  Recursive is " + 
                String.format("%.2f", (double)iterativeTime / recursiveTime) + "x faster");
        } else {
            System.out.println("  Iterative is " + 
                String.format("%.2f", (double)recursiveTime / iterativeTime) + "x faster");
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RecursiveStringPermutations permGen = new RecursiveStringPermutations();
        
        System.out.println("=== String Permutation Generator ===\n");
        
        try {
            // Get input string
            System.out.print("Enter a string to generate permutations: ");
            String input = scanner.nextLine();
            
            if (input == null || input.isEmpty()) {
                System.out.println("Error: Input string cannot be empty.");
                scanner.close();
                return;
            }
            
            // Ask for duplicate handling
            System.out.print("\nInclude duplicate permutations? (y/n): ");
            String duplicateChoice = scanner.nextLine().toLowerCase();
            boolean includeDuplicates = duplicateChoice.startsWith("y");
            
            // Ask for algorithm choice
            System.out.print("Use recursive (r) or iterative (i) algorithm? ");
            String algoChoice = scanner.nextLine().toLowerCase();
            boolean useRecursive = algoChoice.startsWith("r");
            
            // Generate permutations
            List<String> permutations;
            long startTime = System.nanoTime();
            
            if (useRecursive) {
                if (includeDuplicates) {
                    permutations = permGen.generatePermutations(input);
                } else {
                    permutations = permGen.generateUniquePermutations(input);
                }
            } else {
                if (includeDuplicates) {
                    permutations = permGen.generatePermutationsIterative(input);
                } else {
                    permutations = permGen.generateUniquePermutationsIterative(input);
                }
            }
            
            long endTime = System.nanoTime();
            
            // Display results
            System.out.println("\n=== Results ===");
            System.out.println("Algorithm: " + (useRecursive ? "Recursive" : "Iterative"));
            System.out.println("Duplicates: " + (includeDuplicates ? "Included" : "Excluded"));
            System.out.println("Total permutations: " + permutations.size());
            System.out.println("Time taken: " + (endTime - startTime) / 1_000_000.0 + " ms");
            
            // Display permutations if not too many
            if (permutations.size() <= 120) {
                System.out.println("\nAll permutations:");
                int count = 1;
                for (String perm : permutations) {
                    System.out.printf("%3d. %s\n", count++, perm);
                }
            } else {
                System.out.println("\nShowing first 20 permutations:");
                for (int i = 0; i < 20 && i < permutations.size(); i++) {
                    System.out.printf("%3d. %s\n", i + 1, permutations.get(i));
                }
                System.out.println("... (" + (permutations.size() - 20) + " more)");
            }
            
            // Offer performance comparison for shorter strings
            if (input.length() <= 8) {
                System.out.print("\nRun performance comparison? (y/n): ");
                String compareChoice = scanner.nextLine().toLowerCase();
                if (compareChoice.startsWith("y")) {
                    permGen.comparePerformance(input);
                }
            }
            
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}
