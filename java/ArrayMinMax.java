// Exercise 19: Array Min Max
import java.util.*;

public class ArrayMinMax {
    public static void main(String[] args) throws Exception {
        int[] a={
            4,-7,12,3
        }
        ;
        int min=a[0],max=a[0];
        for(int x:a){
            min=Math.min(min,x);
            max=Math.max(max,x);
        }
        System.out.println(min+" "+max);
    }
}
