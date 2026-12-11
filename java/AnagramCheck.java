// Exercise 34: Anagram Check
import java.util.*;

public class AnagramCheck {
    public static void main(String[] args) throws Exception {
        char[] a="listen".toCharArray(),b="silent".toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        System.out.println(Arrays.equals(a,b));
    }
}
