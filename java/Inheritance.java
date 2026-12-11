// Exercise 44: Inheritance
import java.util.*;

public class Inheritance {
    static class Animal {
        void eat(){
            System.out.println("Eating");
        }
    }
    static class Dog extends Animal {
        void bark(){
            System.out.println("Barking");
        }
    }

    public static void main(String[] args) throws Exception {
        Dog d=new Dog();
        d.eat();
        d.bark();
    }
}
