// Exercise 15: Armstrong Number
import java.util.*;

public class ArmstrongNumber {
    public static void main(String[] args) throws Exception {
        int n=153,x=n,sum=0,digits=String.valueOf(n).length();
        while(x>0){
            sum+=(int)Math.pow(x%10,digits);
            x/=10;
        }
        System.out.println(sum==n);
    }
}
