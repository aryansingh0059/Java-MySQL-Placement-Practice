// Exercise 48: Exception Handling
import java.util.*;

public class ExceptionHandling {
    public static void main(String[] args) throws Exception {
        try{
            int divisor=0;
            System.out.println(10/divisor);
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        finally{
            System.out.println("Completed");
        }
    }
}
