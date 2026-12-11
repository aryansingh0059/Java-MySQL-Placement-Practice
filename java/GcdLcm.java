// Exercise 16: Gcd Lcm
import java.util.*;

public class GcdLcm {
    public static void main(String[] args) throws Exception {
        int a=24,b=36,x=a,y=b;
        while(y!=0){
            int r=x%y;
            x=y;
            y=r;
        }
        System.out.println("GCD="+x+", LCM="+(a/x*b));
    }
}
