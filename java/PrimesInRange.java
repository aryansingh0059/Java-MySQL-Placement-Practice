// Exercise 12: Primes In Range
import java.util.*;

public class PrimesInRange {
    public static void main(String[] args) throws Exception {
        for(int n=2;n<=50;n++){
            boolean prime=true;
            for(int i=2;i<=n/i;i++) if(n%i==0){
                prime=false;
                break;
            }
            if(prime) System.out.print(n+" ");
        }
        System.out.println();
    }
}
