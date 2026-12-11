// Exercise 20: Array Average
import java.util.*;

public class ArrayAverage {
    public static void main(String[] args) throws Exception {
        int[] a={
            10,20,30,40
        }
        ;
        long sum=0;
        for(int x:a) sum+=x;
        System.out.println((double)sum/a.length);
    }
}
