import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.HashSet;
import java.util.Set;


public class RecursiveStringPermutationsTest {
    
    private RecursiveStringPermutations permGen;
    
    /**
     * Setup method - runs before each test
     */
    @BeforeEach
    public void setUp() {
        permGen = new RecursiveStringPermutations();
    }
    
    
    /**
     * Test 1: Base case - empty string
     * Expected: Returns list with single empty string
     */
    @Test
    @DisplayName("Test empty string - should return list with empty string")
    public void testEmptyString() {
        List<String> result = permGen.generatePermutations("");
        
        assertEquals(1, result.size(), 
            "Empty string should return 1 permutation");
        assertEquals("", result.get(0), 
            "Permutation should be empty string");
    }
    
    /**
     * Test 2: Base case - single character
     * Expected: Returns list with single character
     */
    @Test
    @DisplayName("Test single character - should return one permutation")
    public void testSingleCharacter() {
        List<String> result = permGen.generatePermutations("a");
        
        assertEquals(1, result.size(), 
            "Single character should have 1 permutation");
        assertEquals("a", result.get(0), 
            "Permutation should be the character itself");
    }
    
    /**
     * Test 3: Base case - two characters
     * Expected: Returns 2! = 2 permutations
     */
    @Test
    @DisplayName("Test two characters - should return 2 permutations")
    public void testTwoCharacters() {
        List<String> result = permGen.generatePermutations("ab");
        
        assertEquals(2, result.size(), 
            "Two distinct characters should have 2 permutations");
        assertTrue(result.contains("ab") && result.contains("ba"), 
            "Should contain both 'ab' and 'ba'");
    }
    
    
    /**
     * Test 4: Recursive case - three characters
     * Expected: Returns 3! = 6 permutations
     */
    @Test
    @DisplayName("Test three characters - should return 6 permutations")
    public void testThreeCharacters() {
        List<String> result = permGen.generatePermutations("abc");
        
        assertEquals(6, result.size(), 
            "Three distinct characters should have 6 permutations");
        
        Set<String> expected = new HashSet<>();
        expected.add("abc");
        expected.add("acb");
        expected.add("bac");
        expected.add("bca");
        expected.add("cab");
        expected.add("cba");
        
        assertTrue(result.containsAll(expected), 
            "Should contain all 6 permutations");
    }
    
    /**
     * Test 5: Recursive case - four characters
     * Expected: Returns 4! = 24 permutations
     */
    @Test
    @DisplayName("Test four characters - should return 24 permutations")
    public void testFourCharacters() {
        List<String> result = permGen.generatePermutations("abcd");
        
        assertEquals(24, result.size(), 
            "Four distinct characters should have 24 permutations");
        
        // Verify all permutations are unique
        Set<String> uniquePerms = new HashSet<>(result);
        assertEquals(24, uniquePerms.size(), 
            "All permutations should be unique");
    }
    
    /**
     * Test 6: Recursive case - string with duplicate characters
     * Expected: Returns n! permutations (including duplicates)
     */
    @Test
    @DisplayName("Test duplicates - should return all permutations including duplicates")
    public void testDuplicateCharacters() {
        List<String> result = permGen.generatePermutations("aab");
        
        assertEquals(6, result.size(), 
            "Should generate 3! = 6 permutations");
        
        // Some permutations will be duplicates
        Set<String> uniquePerms = new HashSet<>(result);
        assertEquals(3, uniquePerms.size(), 
            "Only 3 unique permutations for 'aab'");
        
        assertTrue(uniquePerms.contains("aab"));
        assertTrue(uniquePerms.contains("aba"));
        assertTrue(uniquePerms.contains("baa"));
    }
 
    /**
     * Test 7: Edge case - null input
     * Expected: IllegalArgumentException
     */
    @Test
    @DisplayName("Test null input - should throw exception")
    public void testNullInput() {
        assertThrows(IllegalArgumentException.class, () -> {
            permGen.generatePermutations(null);
        }, "Null input should throw IllegalArgumentException");
    }
    
    /**
     * Test 8: Edge case - string with spaces
     * Expected: Spaces are treated as characters
     */
    @Test
    @DisplayName("Test string with spaces - should treat spaces as characters")
    public void testStringWithSpaces() {
        List<String> result = permGen.generatePermutations("a b");
        
        assertEquals(6, result.size(), 
            "Three characters (including space) should have 6 permutations");
    }
    
    /**
     * Test 9: Edge case - string with special characters
     * Expected: Special characters are permuted normally
     */
    @Test
    @DisplayName("Test special characters - should permute normally")
    public void testSpecialCharacters() {
        List<String> result = permGen.generatePermutations("!@#");
        
        assertEquals(6, result.size(), 
            "Special characters should be permuted normally");
        assertTrue(result.contains("!@#"));
        assertTrue(result.contains("#@!"));
    }
    
    /**
     * Test 10: Edge case - string with numbers
     * Expected: Numbers are permuted normally
     */
    @Test
    @DisplayName("Test numeric characters - should permute normally")
    public void testNumericCharacters() {
        List<String> result = permGen.generatePermutations("123");
        
        assertEquals(6, result.size(), 
            "Numeric strings should be permuted normally");
        assertTrue(result.contains("123"));
        assertTrue(result.contains("321"));
    }
    
    /**
     * Test 11: Feature - unique permutations with no duplicates
     * Expected: Same as regular permutations
     */
    @Test
    @DisplayName("Test unique permutations - no duplicate chars")
    public void testUniquePermutationsNoDuplicates() {
        List<String> result = permGen.generateUniquePermutations("abc");
        
        assertEquals(6, result.size(), 
            "Unique permutations of 'abc' should be 6");
        
        Set<String> uniqueSet = new HashSet<>(result);
        assertEquals(6, uniqueSet.size(), 
            "All permutations should be unique");
    }
    
    /**
     * Test 12: Feature - unique permutations with duplicates
     * Expected: Only unique permutations returned
     */
    @Test
    @DisplayName("Test unique permutations - with duplicate chars")
    public void testUniquePermutationsWithDuplicates() {
        List<String> result = permGen.generateUniquePermutations("aab");
        
        assertEquals(3, result.size(), 
            "Unique permutations of 'aab' should be 3");
        
        assertTrue(result.contains("aab"));
        assertTrue(result.contains("aba"));
        assertTrue(result.contains("baa"));
    }
    
    /**
     * Test 13: Feature - unique permutations with all same characters
     * Expected: Only one permutation
     */
    @Test
    @DisplayName("Test unique permutations - all same chars")
    public void testUniquePermutationsAllSame() {
        List<String> result = permGen.generateUniquePermutations("aaa");
        
        assertEquals(1, result.size(), 
            "All same characters should have 1 unique permutation");
        assertEquals("aaa", result.get(0));
    }
    
    
    /**
     * Test 14: Iterative - empty string
     * Expected: Returns list with empty string
     */
    @Test
    @DisplayName("Test iterative with empty string")
    public void testIterativeEmptyString() {
        List<String> result = permGen.generatePermutationsIterative("");
        
        assertEquals(1, result.size(), 
            "Iterative: empty string should return 1 permutation");
        assertEquals("", result.get(0));
    }
    
    /**
     * Test 15: Iterative - three characters
     * Expected: Returns 6 permutations
     */
    @Test
    @DisplayName("Test iterative with three characters")
    public void testIterativeThreeCharacters() {
        List<String> result = permGen.generatePermutationsIterative("abc");
        
        assertEquals(6, result.size(), 
            "Iterative: three characters should have 6 permutations");
        
        Set<String> resultSet = new HashSet<>(result);
        assertEquals(6, resultSet.size(), 
            "All permutations should be unique");
    }
    
    /**
     * Test 16: Iterative - null input
     * Expected: IllegalArgumentException
     */
    @Test
    @DisplayName("Test iterative with null input")
    public void testIterativeNullInput() {
        assertThrows(IllegalArgumentException.class, () -> {
            permGen.generatePermutationsIterative(null);
        }, "Iterative: null input should throw IllegalArgumentException");
    }
    
    /**
     * Test 17: Compare recursive and iterative results
     * Expected: Both produce same permutations
     */
    @Test
    @DisplayName("Test recursive vs iterative - same results")
    public void testRecursiveVsIterativeSameResults() {
        String input = "abcd";
        
        List<String> recursiveResult = permGen.generatePermutations(input);
        List<String> iterativeResult = permGen.generatePermutationsIterative(input);
        
        assertEquals(recursiveResult.size(), iterativeResult.size(), 
            "Both should produce same number of permutations");
        
        Set<String> recursiveSet = new HashSet<>(recursiveResult);
        Set<String> iterativeSet = new HashSet<>(iterativeResult);
        
        assertEquals(recursiveSet, iterativeSet, 
            "Both should produce same unique permutations");
    }
    
    /**
     * Test 18: Compare unique permutations - recursive vs iterative
     * Expected: Both produce same unique permutations
     */
    @Test
    @DisplayName("Test unique permutations - recursive vs iterative")
    public void testUniquePermutationsComparison() {
        String input = "aabb";
        
        List<String> recursiveResult = permGen.generateUniquePermutations(input);
        List<String> iterativeResult = permGen.generateUniquePermutationsIterative(input);
        
        Set<String> recursiveSet = new HashSet<>(recursiveResult);
        Set<String> iterativeSet = new HashSet<>(iterativeResult);
        
        assertEquals(recursiveSet, iterativeSet, 
            "Both should produce same unique permutations");
    }
    
    /**
     * Test 19: Performance - verify factorial growth
     * Expected: Permutation count matches factorial
     */
    @Test
    @DisplayName("Test factorial growth - verify n! permutations")
    public void testFactorialGrowth() {
        // Test various sizes
        assertEquals(1, permGen.generatePermutations("a").size());     // 1!
        assertEquals(2, permGen.generatePermutations("ab").size());    // 2!
        assertEquals(6, permGen.generatePermutations("abc").size());   // 3!
        assertEquals(24, permGen.generatePermutations("abcd").size()); // 4!
        assertEquals(120, permGen.generatePermutations("abcde").size()); // 5!
    }
    
    /**
     * Test 20: Performance - reasonable execution time
     * Expected: Completes within timeout
     */
    @Test
    @DisplayName("Test performance - should complete in reasonable time")
    @Timeout(2) // Should complete within 2 seconds
    public void testPerformanceReasonableTime() {
        // 6 characters = 720 permutations
        List<String> result = permGen.generatePermutations("abcdef");
        
        assertEquals(720, result.size(), 
            "6 characters should produce 720 permutations");
    }
    
    /**
     * Test 21: Verify all permutations have correct length
     * Expected: All permutations same length as input
     */
    @Test
    @DisplayName("Test all permutations have correct length")
    public void testPermutationLength() {
        String input = "test";
        List<String> result = permGen.generatePermutations(input);
        
        for (String perm : result) {
            assertEquals(input.length(), perm.length(), 
                "Each permutation should have same length as input");
        }
    }
    
    /**
     * Test 22: Verify all permutations contain same characters
     * Expected: Each permutation contains same characters as input
     */
    @Test
    @DisplayName("Test all permutations contain same characters")
    public void testPermutationCharacters() {
        String input = "abc";
        List<String> result = permGen.generatePermutations(input);
        
        for (String perm : result) {
            char[] inputChars = input.toCharArray();
            char[] permChars = perm.toCharArray();
            java.util.Arrays.sort(inputChars);
            java.util.Arrays.sort(permChars);
            
            assertArrayEquals(inputChars, permChars, 
                "Each permutation should contain same characters as input");
        }
    }
    
    /**
     * Test 23: Operation counting - recursive
     * Expected: Operations are counted
     */
    @Test
    @DisplayName("Test operation counting works")
    public void testOperationCounting() {
        permGen.generatePermutations("abc");
        long recursiveOps = permGen.getRecursiveOperations();
        
        assertTrue(recursiveOps > 0, 
            "Recursive operations should be counted");
        
        permGen.generatePermutationsIterative("abc");
        long iterativeOps = permGen.getIterativeOperations();
        
        assertTrue(iterativeOps > 0, 
            "Iterative operations should be counted");
    }
    
    /**
     * Test 24: Empty string unique permutations
     * Expected: Returns list with empty string
     */
    @Test
    @DisplayName("Test unique permutations with empty string")
    public void testUniquePermutationsEmpty() {
        List<String> result = permGen.generateUniquePermutations("");
        
        assertEquals(1, result.size());
        assertEquals("", result.get(0));
    }
    
    /**
     * Test 25: Iterative unique permutations
     * Expected: Returns only unique permutations
     */
    @Test
    @DisplayName("Test iterative unique permutations")
    public void testIterativeUniquePermutations() {
        List<String> result = permGen.generateUniquePermutationsIterative("aab");
        
        assertEquals(3, result.size(), 
            "Should return 3 unique permutations");
        
        Set<String> uniqueSet = new HashSet<>(result);
        assertEquals(3, uniqueSet.size(), 
            "All should be unique");
    }
}
