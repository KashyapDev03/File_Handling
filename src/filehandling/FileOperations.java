package filehandling;

import java.io.*;
import java.util.*;

public class FileOperations {
    private static final String FILE_NAME= "File Handling Utility.txt";
    
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        System.out.println(" === JAVA FILE OPERATIONS ===");
        
        while (true) {
            System.out.println("\nChoose an Operation:");
            System.out.println("1. Write to file (overwrite)");
            System.out.println("2. Read file");
            System.out.println("3. Append to file");
            System.out.println("4. Replace specific line");
            System.out.println("5. Deleting your file");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = sc.nextInt();
            sc.nextLine();
            
            switch(choice) {
                case 1:
                    System.out.print("Enter text to write (overwrite): ");
                    String writeData = sc.nextLine();   
                    writeToFile(writeData);
                    break;
                    
                case 2:
                    readFromFile();
                    break;
                    
                case 3: 
                    System.out.print("Enter text to append: ");
                    String appendData = sc.nextLine();
                    appendToFile(appendData);
                    break;
                    
                case 4: 
                    System.out.print("Enter line number to replace (starting from 1): ");
                    int lineNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new content: ");
                    String newContent = sc.nextLine();
                    replaceLine(lineNo, newContent);
                    break; 
                    
                case 5: 
                    System.out.println("Deleting your file");
                    File myFile = new File("File Handling Utility.txt");
                    if(myFile.delete()) {
                        System.out.println("File " + myFile.getName() + " is deleted successfully");
                    } else {
                        System.out.println("Some problem occurred while deleting the file");
                    }
                    break;
                    
                case 6:
                    System.out.println("Exiting program.");
                    return;
                    
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    public static void writeToFile(String data) {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);
            writer.write(data);
            System.out.println("File written successfully.");
        }catch(IOException e) {
            System.out.println("Error writing to file " + e.getMessage());
        }
    }
    
    public static void readFromFile() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            int lineNumber = 1;
            System.out.println("\nFile Contents: ");
            while ((line = reader.readLine()) != null) {
                System.out.println(lineNumber++ + ": " + line);
            }
        }catch(FileNotFoundException e) {
            System.out.println("File Not Found.");
        }catch  (IOException e) {
            System.out.println("Error reading from file " + e.getMessage());
        }
    }
    
    public static void appendToFile(String data) {
        try {
            BufferedWriter writer = new BufferedWriter (new FileWriter(FILE_NAME, true));
            writer.newLine();
            writer.write(data);
            System.out.println("Data append successfully.");
        }catch(IOException e) {
            System.out.println("Error appending to file " + e.getMessage());
        }
    }
     public static void replaceLine(int lineNumber, String newContent) {
        try {
            List<String> lines = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    lines.add(line);
                }
            }

            if (lineNumber < 1 || lineNumber > lines.size()) {
                System.out.println("Invalid line number.");
                return;
            }

            lines.set(lineNumber - 1, newContent); // replace line
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
                for (String l : lines) {
                    writer.write(l);
                    writer.newLine();
                }
            }

            System.out.println("Line replaced successfully.");

        } catch (IOException e) {
            System.out.println("Error replacing line: " + e.getMessage());
        }
    }
}
