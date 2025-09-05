import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

public class FileHandling {
    
    public static void writeToFile() {
        try {
            FileWriter writer = new FileWriter("sample.txt");
            writer.write("Hello, this is a sample file!\n");
            writer.write("Java file handling example.\n");
            writer.close();
            System.out.println("File written successfully!");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
    
    public static void readFromFile() {
        try {
            File file = new File("sample.txt");
            Scanner scanner = new Scanner(file);
            System.out.println("Reading from file:");
            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
    
    public static void bufferedExample() {
        try {
            // Writing with BufferedWriter
            BufferedWriter writer = new BufferedWriter(new FileWriter("buffered.txt"));
            writer.write("Line 1\n");
            writer.write("Line 2\n");
            writer.write("Line 3\n");
            writer.close();
            
            // Reading with BufferedReader
            BufferedReader reader = new BufferedReader(new FileReader("buffered.txt"));
            String line;
            System.out.println("Buffered reading:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Buffered I/O error: " + e.getMessage());
        }
    }
    
    public static void fileOperations() {
        File file = new File("test.txt");
        
        try {
            // Create file
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists");
            }
            
            // File information
            System.out.println("File name: " + file.getName());
            System.out.println("Absolute path: " + file.getAbsolutePath());
            System.out.println("File size: " + file.length() + " bytes");
            System.out.println("Can read: " + file.canRead());
            System.out.println("Can write: " + file.canWrite());
            
        } catch (IOException e) {
            System.out.println("File operation error: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== File Handling Examples ===");
        
        writeToFile();
        readFromFile();
        bufferedExample();
        fileOperations();
        
        // Clean up files
        try {
            Files.deleteIfExists(Paths.get("sample.txt"));
            Files.deleteIfExists(Paths.get("buffered.txt"));
            Files.deleteIfExists(Paths.get("test.txt"));
            System.out.println("Cleanup completed");
        } catch (IOException e) {
            System.out.println("Cleanup error: " + e.getMessage());
        }
    }
}