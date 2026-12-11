// Exercise 31: String Palindrome
import java.util.*;

public class StringPalindrome {
    public static void main(String[] args) throws Exception {
        String s="Never odd or even".replaceAll("[^A-Za-z0-9]","").toLowerCase(Locale.ROOT);
        System.out.println(s.equals(new StringBuilder(s).reverse().toString()));
    }
}
