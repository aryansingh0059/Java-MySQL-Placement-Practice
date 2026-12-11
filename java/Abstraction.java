// Exercise 46: Abstraction
import java.util.*;

public class Abstraction {
    abstract static class Shape {
        abstract double area();
    }
    static class Circle extends Shape {
        double radius;
        Circle(double r){
            radius=r;
        }
        double area(){
            return Math.PI*radius*radius;
        }
    }

    public static void main(String[] args) throws Exception {
        Shape s=new Circle(3);
        System.out.println(s.area());
    }
}
