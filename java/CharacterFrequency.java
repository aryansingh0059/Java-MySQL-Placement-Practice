// Exercise 33: Character Frequency
import java.util.*;

public class CharacterFrequency {
    public static void main(String[] args) throws Exception {
        Map<Character,Integer> counts=new LinkedHashMap<>();
        for(char c:"banana".toCharArray()) counts.merge(c,1,Integer::sum);
        System.out.println(counts);
    }
}
