// Exercise 23: Linear Search
import java.util.*;

public class LinearSearch {
    public static void main(String[] args) throws Exception {
        int[] a={
            4,8,2,9
        }
        ;
        int target=2,index=-1;
        for(int i=0;i<a.length;i++) if(a[i]==target){
            index=i;
            break;
        }
        System.out.println(index);
    }
}
