// Exercise 11: Prime Check
import java.util.*;

public class PrimeCheck {
    public static void main(String[] args) throws Exception {
        int n=29;
        boolean prime=n>=2;
        for(int i=2;i<=n/i && prime;i++) if(n%i==0) prime=false;
        System.out.println(prime);
    }
}
