// Exercise 49: File Handling
import java.util.*;

public class FileHandling {
    public static void main(String[] args) throws Exception {
        java.nio.file.Path file=java.nio.file.Files.createTempFile("java-practice-",".txt");
        try{
            java.nio.file.Files.writeString(file,"Java file handling");
            System.out.println(java.nio.file.Files.readString(file));
        }
        finally{
            java.nio.file.Files.deleteIfExists(file);
        }
    }
}
