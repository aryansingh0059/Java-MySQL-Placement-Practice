// Exercise 21: Second Largest
import java.util.*;

public class SecondLargest {
    public static void main(String[] args) throws Exception {
        int[] a={
            9,9,3,7
        }
        ;
        System.out.println(Arrays.stream(a).distinct().boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow());
    }
}
