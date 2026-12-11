// Exercise 32: Vowel Count
import java.util.*;

public class VowelCount {
    public static void main(String[] args) throws Exception {
        String s="Cognizant".toLowerCase(Locale.ROOT);
        int count=0;
        for(char c:s.toCharArray()) if("aeiou".indexOf(c)>=0) count++;
        System.out.println(count);
    }
}
