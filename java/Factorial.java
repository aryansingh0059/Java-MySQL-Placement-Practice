// Exercise 09: Factorial
import java.util.*;

public class Factorial {
    public static void main(String[] args) throws Exception {
        int n=10;
        long result=1;
        for(int i=2;i<=n;i++) result*=i;
        System.out.println(result);
    }
}
