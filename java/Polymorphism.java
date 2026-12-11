// Exercise 45: Polymorphism
import java.util.*;

public class Polymorphism {
    static class Animal {
        void sound(){
            System.out.println("Sound");
        }
    }
    static class Dog extends Animal {
        @Override void sound(){
            System.out.println("Bark");
        }
    }

    public static void main(String[] args) throws Exception {
        Animal a=new Dog();
        a.sound();
    }
}
