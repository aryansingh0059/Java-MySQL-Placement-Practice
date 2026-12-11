// Exercise 06: Grade Calculator
import java.util.*;

public class GradeCalculator {
    public static void main(String[] args) throws Exception {
        int score=84;
        System.out.println(score>=90?"A":score>=75?"B":score>=60?"C":score>=40?"D":"F");
    }
}
