// Exercise 47: Interface Demo
import java.util.*;

public class InterfaceDemo {
    interface Payment {
        void pay(int amount);
    }
    static class CardPayment implements Payment {
        public void pay(int amount){
            System.out.println("Simulated payment: "+amount);
        }
    }

    public static void main(String[] args) throws Exception {
        Payment p=new CardPayment();
        p.pay(250);
    }
}
