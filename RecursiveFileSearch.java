import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class RecursiveFileSearch {
    
    // Store found file paths for each searched filename
    private Map<String, List<String>> searchResults;
    // Store count of occurrences for each file
    private Map<String, Integer> fileCountMap;
    // Flag for case-sensitive search
    private boolean caseSensitive;
    
    /**
     * Constructor - initializes data structures and search mode
     * 
     * @param caseSensitive true for case-sensitive search, false otherwise
     */
    public RecursiveFileSearch(boolean caseSensitive) {
        this.searchResults = new HashMap<>();
        this.fileCountMap = new HashMap<>();
        this.caseSensitive = caseSensitive;
    }
    
    /**
     * Default constructor - creates case-sensitive search by default
     */
    public RecursiveFileSearch() {
        this(true);
    }

    public void recursiveSearch(File directory, String fileName) {
        // Validate input
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }
        
        // Base case: if not a directory or doesn't exist, return
        if (directory == null || !directory.exists() || !directory.isDirectory()) {
            return;
        }
        
        // Get list of files in current directory
        File[] files = directory.listFiles();
        
        // Handle case where listFiles() returns null (permission issues, etc.)
        if (files == null) {
            return;
        }
        
        // Iterate through all files in current directory
        for (File file : files) {
            try {
                if (file.isDirectory()) {
                    // Recursive case: search in subdirectory
                    recursiveSearch(file, fileName);
                } else {
                    // Check if filename matches (case-sensitive or insensitive)
                    boolean matches;
                    if (caseSensitive) {
                        matches = file.getName().equals(fileName);
                    } else {
                        matches = file.getName().equalsIgnoreCase(fileName);
                    }
                    
                    if (matches) {
                        // Store the found file path
                        searchResults.computeIfAbsent(fileName, k -> new ArrayList<>())
                                    .add(file.getAbsolutePath());
                        // Increment count
                        fileCountMap.put(fileName, fileCountMap.getOrDefault(fileName, 0) + 1);
                    }
                }
            } catch (SecurityException e) {
                // Handle permission errors gracefully
                System.err.println("Access denied to: " + file.getAbsolutePath());
            }
        }
    }

    public void searchMultipleFiles(File directory, String[] fileNames) {
        // Validate directory
        if (directory == null || !directory.exists()) {
            throw new IllegalArgumentException("Directory does not exist: " + 
                (directory == null ? "null" : directory.getPath()));
        }
        
        if (!directory.isDirectory()) {
            throw new IllegalArgumentException("Path is not a directory: " + directory.getPath());
        }
        
        if (fileNames == null || fileNames.length == 0) {
            throw new IllegalArgumentException("File names array cannot be null or empty");
        }
        
        // Clear previous results
        searchResults.clear();
        fileCountMap.clear();
        
        // Search for each file
        for (String fileName : fileNames) {
            if (fileName != null && !fileName.trim().isEmpty()) {
                recursiveSearch(directory, fileName);
            }
        }
    }
    
    /**
     * Displays search results for all files
     */
    public void displayResults() {
        if (searchResults.isEmpty()) {
            System.out.println("No files found.");
            return;
        }
        
        System.out.println("\n=== Search Results ===");
        for (Map.Entry<String, List<String>> entry : searchResults.entrySet()) {
            String fileName = entry.getKey();
            List<String> paths = entry.getValue();
            int count = fileCountMap.getOrDefault(fileName, 0);
            
            System.out.println("\nFile: " + fileName);
            System.out.println("Found " + count + " occurrence(s):");
            for (String path : paths) {
                System.out.println("  - " + path);
            }
        }
    }

    public int getFileCount(String fileName) {
        return fileCountMap.getOrDefault(fileName, 0);
    }
    

    public List<String> getFilePaths(String fileName) {
        return searchResults.getOrDefault(fileName, new ArrayList<>());
    }
    
    /**
     * Clears all search results
     */
    public void clearResults() {
        searchResults.clear();
        fileCountMap.clear();
    }

    public static void main(String[] args) {
        // Check for minimum arguments
        if (args.length < 2) {
            System.out.println("Usage: java RecursiveFileSearch <directory_path> <file_name1> [file_name2] ... [-i]");
            System.out.println("  -i : case-insensitive search (optional)");
            System.out.println("\nExample: java RecursiveFileSearch C:\\Users\\Documents file.txt data.csv -i");
            return;
        }
        
        try {
            // Parse arguments
            String directoryPath = args[0];
            boolean caseInsensitive = false;
            List<String> fileNamesList = new ArrayList<>();
            
            // Check for -i flag and collect file names
            for (int i = 1; i < args.length; i++) {
                if (args[i].equals("-i")) {
                    caseInsensitive = true;
                } else {
                    fileNamesList.add(args[i]);
                }
            }
            
            if (fileNamesList.isEmpty()) {
                System.out.println("Error: At least one file name must be specified.");
                return;
            }
            
            String[] fileNames = fileNamesList.toArray(new String[0]);
            
            // Create directory object
            File directory = new File(directoryPath);
            
            // Create search instance
            RecursiveFileSearch searcher = new RecursiveFileSearch(!caseInsensitive);
            
            // Display search configuration
            System.out.println("Searching in: " + directory.getAbsolutePath());
            System.out.println("Search mode: " + (caseInsensitive ? "Case-insensitive" : "Case-sensitive"));
            System.out.println("Files to search: " + String.join(", ", fileNames));
            System.out.println("\nSearching...\n");
            
            // Perform search
            searcher.searchMultipleFiles(directory, fileNames);
            
            // Display results
            searcher.displayResults();
            
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}