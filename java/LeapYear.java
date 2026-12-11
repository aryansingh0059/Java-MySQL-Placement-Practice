// Exercise 05: Leap Year
import java.util.*;

public class LeapYear {
    public static void main(String[] args) throws Exception {
        int y=2024;
        System.out.println(y%400==0 || (y%4==0 && y%100!=0));
    }
}
