// Exercise 26: Selection Sort
import java.util.*;

public class SelectionSort {
    public static void main(String[] args) throws Exception {
        int[] a={
            5,2,8,1
        }
        ;
        for(int i=0;i<a.length-1;i++){
            int m=i;
            for(int k=i+1;k<a.length;k++) if(a[k]<a[m])m=k;
            int t=a[i];
            a[i]=a[m];
            a[m]=t;
        }
        System.out.println(Arrays.toString(a));
    }
}
