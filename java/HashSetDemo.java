// Exercise 39: Hash Set Demo
import java.util.*;

public class HashSetDemo {
    public static void main(String[] args) throws Exception {
        Set<Integer> values=new HashSet<>(List.of(1,2,2,3));
        System.out.println(new TreeSet<>(values));
    }
}
