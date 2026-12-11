// Exercise 25: Bubble Sort
import java.util.*;

public class BubbleSort {
    public static void main(String[] args) throws Exception {
        int[] a={
            5,2,8,1
        }
        ;
        for(int i=0;i<a.length-1;i++) for(int k=0;k<a.length-1-i;k++) if(a[k]>a[k+1]){
            int t=a[k];
            a[k]=a[k+1];
            a[k+1]=t;
        }
        System.out.println(Arrays.toString(a));
    }
}
