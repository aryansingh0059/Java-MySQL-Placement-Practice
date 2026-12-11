// Exercise 42: Class And Object
import java.util.*;

public class ClassAndObject {
    static class Student {
        String name;
        int marks;
        Student(String name,int marks){
            this.name=name;
            this.marks=marks;
        }
        void display(){
            System.out.println(name+": "+marks);
        }
    }

    public static void main(String[] args) throws Exception {
        Student student=new Student("Asha",85);
        student.display();
    }
}
