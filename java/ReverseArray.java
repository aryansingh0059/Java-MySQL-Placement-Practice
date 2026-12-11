// Exercise 22: Reverse Array
import java.util.*;

public class ReverseArray {
    public static void main(String[] args) throws Exception {
        int[] a={
            1,2,3,4
        }
        ;
        for(int l=0,r=a.length-1;l<r;l++,r--){
            int t=a[l];
            a[l]=a[r];
            a[r]=t;
        }
        System.out.println(Arrays.toString(a));
    }
}
