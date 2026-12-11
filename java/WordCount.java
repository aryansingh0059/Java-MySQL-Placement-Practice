// Exercise 35: Word Count
import java.util.*;

public class WordCount {
    public static void main(String[] args) throws Exception {
        String s="Java makes coding fun";
        System.out.println(s.isBlank()?0:s.trim().split("\\s+").length);
    }
}
