package filehandling;

import java.io.*;

public class File_Handling_Practice {
    private static final String fileName = "abc.txt";
    public static void main(String[] args) throws IOException{
        System.out.println(" === File Handling in Java === ");
//        File file = new File("abc.txt");
//        file.createNewFile();
//        System.out.println(file.exists());
        
        FileWriter fw = new FileWriter(fileName);
        try (BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write("This is updated code");
        }
        
        FileReader fr = new FileReader("abc.txt");
        try (BufferedReader br = new BufferedReader(fr)) {
            System.out.println(br.readLine());
        }
    }
}
