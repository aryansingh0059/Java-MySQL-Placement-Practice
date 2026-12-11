// Exercise 38: Hash Map Demo
import java.util.*;

public class HashMapDemo {
    public static void main(String[] args) throws Exception {
        Map<String,Integer> marks=new HashMap<>();
        marks.put("Java",85);
        marks.put("SQL",90);
        System.out.println(marks.getOrDefault("Python",0));
        System.out.println(new TreeMap<>(marks));
    }
}
