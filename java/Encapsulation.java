// Exercise 43: Encapsulation
import java.util.*;

public class Encapsulation {
    static class Account {
        private int balance;
        void deposit(int amount){
            if(amount<=0)throw new IllegalArgumentException("Positive amount required");
            balance+=amount;
        }
        int getBalance(){
            return balance;
        }
    }

    public static void main(String[] args) throws Exception {
        Account a=new Account();
        a.deposit(500);
        System.out.println(a.getBalance());
    }
}
