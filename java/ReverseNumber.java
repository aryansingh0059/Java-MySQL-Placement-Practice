// Exercise 13: Reverse Number
import java.util.*;

public class ReverseNumber {
    public static void main(String[] args) throws Exception {
        int n=12345,rev=0;
        while(n!=0){
            rev=rev*10+n%10;
            n/=10;
        }
        System.out.println(rev);
    }
}
