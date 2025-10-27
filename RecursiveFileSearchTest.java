import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


public class RecursiveFileSearchTest {
    
    @TempDir
    Path tempDir;
    
    private RecursiveFileSearch searcher;
    
    /**
     * Setup method - runs before each test
     */
    @BeforeEach
    public void setUp() {
        searcher = new RecursiveFileSearch(true); // Case-sensitive by default
    }
    
    /**
     * Cleanup method - runs after each test
     */
    @AfterEach
    public void tearDown() {
        searcher.clearResults();
    }
    
    
    /**
     * Test 1: Base case - empty directory
     * Expected: No files found
     */
    @Test
    @DisplayName("Test empty directory - should find no files")
    public void testEmptyDirectory() {
        File emptyDir = tempDir.toFile();
        searcher.recursiveSearch(emptyDir, "test.txt");
        
        assertEquals(0, searcher.getFileCount("test.txt"), 
            "Empty directory should result in 0 files found");
        assertTrue(searcher.getFilePaths("test.txt").isEmpty(), 
            "File paths list should be empty");
    }
    
    /**
     * Test 2: Base case - single file in directory
     * Expected: File is found
     */
    @Test
    @DisplayName("Test single file in directory - should find the file")
    public void testSingleFileInDirectory() throws IOException {
        // Create a test file
        Path testFile = tempDir.resolve("test.txt");
        Files.createFile(testFile);
        
        searcher.recursiveSearch(tempDir.toFile(), "test.txt");
        
        assertEquals(1, searcher.getFileCount("test.txt"), 
            "Should find exactly 1 file");
        assertEquals(1, searcher.getFilePaths("test.txt").size(), 
            "Should have 1 path in results");
    }
    
    /**
     * Test 3: Base case - file not found
     * Expected: No files found
     */
    @Test
    @DisplayName("Test file not found - should return zero results")
    public void testFileNotFound() throws IOException {
        // Create a different file
        Files.createFile(tempDir.resolve("other.txt"));
        
        searcher.recursiveSearch(tempDir.toFile(), "notfound.txt");
        
        assertEquals(0, searcher.getFileCount("notfound.txt"), 
            "Non-existent file should have count 0");
    }
 

    
    /**
     * Test 4: Recursive case - file in nested subdirectory
     * Expected: File is found in subdirectory
     */
    @Test
    @DisplayName("Test nested directory - should find file in subdirectory")
    public void testNestedDirectory() throws IOException {
        // Create directory structure: tempDir/subdir1/subdir2/test.txt
        Path subdir1 = tempDir.resolve("subdir1");
        Path subdir2 = subdir1.resolve("subdir2");
        Files.createDirectories(subdir2);
        Files.createFile(subdir2.resolve("test.txt"));
        
        searcher.recursiveSearch(tempDir.toFile(), "test.txt");
        
        assertEquals(1, searcher.getFileCount("test.txt"), 
            "Should find file in nested subdirectory");
        assertTrue(searcher.getFilePaths("test.txt").get(0).contains("subdir2"), 
            "Path should contain subdirectory name");
    }
    
    /**
     * Test 5: Recursive case - multiple files with same name in different directories
     * Expected: All files are found and counted
     */
    @Test
    @DisplayName("Test multiple occurrences - should count all instances")
    public void testMultipleOccurrences() throws IOException {
        // Create multiple files with same name
        Files.createFile(tempDir.resolve("test.txt"));
        
        Path subdir1 = tempDir.resolve("subdir1");
        Files.createDirectories(subdir1);
        Files.createFile(subdir1.resolve("test.txt"));
        
        Path subdir2 = tempDir.resolve("subdir2");
        Files.createDirectories(subdir2);
        Files.createFile(subdir2.resolve("test.txt"));
        
        searcher.recursiveSearch(tempDir.toFile(), "test.txt");
        
        assertEquals(3, searcher.getFileCount("test.txt"), 
            "Should find all 3 occurrences");
        assertEquals(3, searcher.getFilePaths("test.txt").size(), 
            "Should have 3 paths in results");
    }
    
    /**
     * Test 6: Recursive case - deep nesting (5 levels)
     * Expected: File is found at deepest level
     */
    @Test
    @DisplayName("Test deep nesting - should handle multiple levels")
    public void testDeepNesting() throws IOException {
        // Create 5 levels of nesting
        Path current = tempDir;
        for (int i = 1; i <= 5; i++) {
            current = current.resolve("level" + i);
            Files.createDirectories(current);
        }
        Files.createFile(current.resolve("deep.txt"));
        
        searcher.recursiveSearch(tempDir.toFile(), "deep.txt");
        
        assertEquals(1, searcher.getFileCount("deep.txt"), 
            "Should find file at depth 5");
    }
    

    
    /**
     * Test 7: Edge case - null file name
     * Expected: IllegalArgumentException
     */
    @Test
    @DisplayName("Test null filename - should throw exception")
    public void testNullFileName() {
        assertThrows(IllegalArgumentException.class, () -> {
            searcher.recursiveSearch(tempDir.toFile(), null);
        }, "Null filename should throw IllegalArgumentException");
    }
    
    /**
     * Test 8: Edge case - empty file name
     * Expected: IllegalArgumentException
     */
    @Test
    @DisplayName("Test empty filename - should throw exception")
    public void testEmptyFileName() {
        assertThrows(IllegalArgumentException.class, () -> {
            searcher.recursiveSearch(tempDir.toFile(), "");
        }, "Empty filename should throw IllegalArgumentException");
    }
    
    /**
     * Test 9: Edge case - non-existent directory
     * Expected: No exception, no files found
     */
    @Test
    @DisplayName("Test non-existent directory - should handle gracefully")
    public void testNonExistentDirectory() {
        File nonExistent = new File(tempDir.toFile(), "nonexistent");
        
        assertDoesNotThrow(() -> {
            searcher.recursiveSearch(nonExistent, "test.txt");
        }, "Non-existent directory should not throw exception");
        
        assertEquals(0, searcher.getFileCount("test.txt"), 
            "Should find no files in non-existent directory");
    }
    
    /**
     * Test 10: Edge case - null directory
     * Expected: No exception, no files found
     */
    @Test
    @DisplayName("Test null directory - should handle gracefully")
    public void testNullDirectory() {
        assertDoesNotThrow(() -> {
            searcher.recursiveSearch(null, "test.txt");
        }, "Null directory should not throw exception");
        
        assertEquals(0, searcher.getFileCount("test.txt"), 
            "Should find no files with null directory");
    }
    

    
  
    /**
     * Test 13: Feature - multiple file search
     * Expected: All specified files are found
     */
    @Test
    @DisplayName("Test multiple file search - should find all specified files")
    public void testMultipleFileSearch() throws IOException {
        Files.createFile(tempDir.resolve("file1.txt"));
        Files.createFile(tempDir.resolve("file2.txt"));
        Files.createFile(tempDir.resolve("file3.txt"));
        
        String[] fileNames = {"file1.txt", "file2.txt", "file3.txt"};
        searcher.searchMultipleFiles(tempDir.toFile(), fileNames);
        
        assertEquals(1, searcher.getFileCount("file1.txt"));
        assertEquals(1, searcher.getFileCount("file2.txt"));
        assertEquals(1, searcher.getFileCount("file3.txt"));
    }
    
    /**
     * Test 14: Feature - search with file extensions
     * Expected: Only exact filename matches
     */
    @Test
    @DisplayName("Test file extensions - should match exact extension")
    public void testFileExtensions() throws IOException {
        Files.createFile(tempDir.resolve("test.txt"));
        Files.createFile(tempDir.resolve("test.doc"));
        Files.createFile(tempDir.resolve("test.pdf"));
        
        searcher.recursiveSearch(tempDir.toFile(), "test.txt");
        
        assertEquals(1, searcher.getFileCount("test.txt"), 
            "Should only find file with exact extension");
    }
    
    /**
     * Test 15: Feature - clear results
     * Expected: Results are cleared
     */
    @Test
    @DisplayName("Test clear results - should reset all data")
    public void testClearResults() throws IOException {
        Files.createFile(tempDir.resolve("test.txt"));
        searcher.recursiveSearch(tempDir.toFile(), "test.txt");
        
        assertEquals(1, searcher.getFileCount("test.txt"));
        
        searcher.clearResults();
        
        assertEquals(0, searcher.getFileCount("test.txt"), 
            "Count should be 0 after clearing results");
        assertTrue(searcher.getFilePaths("test.txt").isEmpty(), 
            "Paths should be empty after clearing results");
    }
    
    /**
     * Test 16: Feature - mixed files and directories
     * Expected: Only files are counted, directories are recursed
     */
    @Test
    @DisplayName("Test mixed content - should handle files and directories")
    public void testMixedContent() throws IOException {
        // Create files and directories with same name pattern
        Files.createFile(tempDir.resolve("test.txt"));
        Path subdir = tempDir.resolve("subdir");
        Files.createDirectories(subdir);
        Files.createFile(subdir.resolve("test.txt"));
        Files.createFile(subdir.resolve("other.txt"));
        
        searcher.recursiveSearch(tempDir.toFile(), "test.txt");
        
        assertEquals(2, searcher.getFileCount("test.txt"), 
            "Should find files in root and subdirectory");
    }
    
    /**
     * Test 17: Edge case - searchMultipleFiles with invalid directory
     * Expected: IllegalArgumentException
     */
    @Test
    @DisplayName("Test searchMultipleFiles with invalid directory")
    public void testSearchMultipleFilesInvalidDirectory() {
        File nonExistent = new File("nonexistent_directory");
        String[] files = {"test.txt"};
        
        assertThrows(IllegalArgumentException.class, () -> {
            searcher.searchMultipleFiles(nonExistent, files);
        }, "Should throw exception for non-existent directory");
    }
    
    /**
     * Test 18: Edge case - searchMultipleFiles with null array
     * Expected: IllegalArgumentException
     */
    @Test
    @DisplayName("Test searchMultipleFiles with null array")
    public void testSearchMultipleFilesNullArray() {
        assertThrows(IllegalArgumentException.class, () -> {
            searcher.searchMultipleFiles(tempDir.toFile(), null);
        }, "Should throw exception for null file array");
    }
    
    /**
     * Test 19: Edge case - searchMultipleFiles with empty array
     * Expected: IllegalArgumentException
     */
    @Test
    @DisplayName("Test searchMultipleFiles with empty array")
    public void testSearchMultipleFilesEmptyArray() {
        String[] emptyArray = {};
        
        assertThrows(IllegalArgumentException.class, () -> {
            searcher.searchMultipleFiles(tempDir.toFile(), emptyArray);
        }, "Should throw exception for empty file array");
    }
    
    /**
     * Test 20: Performance - large directory structure
     * Expected: Completes in reasonable time
     */
    @Test
    @DisplayName("Test performance with large directory structure")
    @Timeout(5) // Should complete within 5 seconds
    public void testPerformanceLargeStructure() throws IOException {
        // Create 100 files across 10 directories
        for (int i = 0; i < 10; i++) {
            Path subdir = tempDir.resolve("dir" + i);
            Files.createDirectories(subdir);
            for (int j = 0; j < 10; j++) {
                Files.createFile(subdir.resolve("file" + j + ".txt"));
            }
        }
        
        // Add target file
        Files.createFile(tempDir.resolve("target.txt"));
        
        long startTime = System.currentTimeMillis();
        searcher.recursiveSearch(tempDir.toFile(), "target.txt");
        long duration = System.currentTimeMillis() - startTime;
        
        assertEquals(1, searcher.getFileCount("target.txt"));
        assertTrue(duration < 5000, "Search should complete within 5 seconds");
    }
}
