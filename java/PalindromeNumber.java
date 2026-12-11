// Exercise 14: Palindrome Number
import java.util.*;

public class PalindromeNumber {
    public static void main(String[] args) throws Exception {
        int n=1221,x=n,rev=0;
        while(x>0){
            rev=rev*10+x%10;
            x/=10;
        }
        System.out.println(n==rev);
    }
}
