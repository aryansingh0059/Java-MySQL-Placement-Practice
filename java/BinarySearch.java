// Exercise 24: Binary Search
import java.util.*;

public class BinarySearch {
    public static void main(String[] args) throws Exception {
        int[] a={
            1,4,7,9,12
        }
        ;
        int target=9,l=0,r=a.length-1,index=-1;
        while(l<=r){
            int m=l+(r-l)/2;
            if(a[m]==target){
                index=m;
                break;
            }
            if(a[m]<target)l=m+1;
            else r=m-1;
        }
        System.out.println(index);
    }
}
