// Exercise 27: Insertion Sort
import java.util.*;

public class InsertionSort {
    public static void main(String[] args) throws Exception {
        int[] a={
            5,2,8,1
        }
        ;
        for(int i=1;i<a.length;i++){
            int v=a[i],k=i-1;
            while(k>=0&&a[k]>v){
                a[k+1]=a[k];
                k--;
            }
            a[k+1]=v;
        }
        System.out.println(Arrays.toString(a));
    }
}
