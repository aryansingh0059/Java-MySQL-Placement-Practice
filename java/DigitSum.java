// Exercise 17: Digit Sum
import java.util.*;

public class DigitSum {
    public static void main(String[] args) throws Exception {
        int n=54321,sum=0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }
        System.out.println(sum);
    }
}
