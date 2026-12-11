// Exercise 36: Remove Duplicates
import java.util.*;

public class RemoveDuplicates {
    public static void main(String[] args) throws Exception {
        int[] a={
            1,2,2,3,1
        }
        ;
        System.out.println(Arrays.toString(Arrays.stream(a).distinct().toArray()));
    }
}
