// Exercise 37: Array List Demo
import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) throws Exception {
        List<String> names=new ArrayList<>(List.of("Asha","Ravi"));
        names.add("Neha");
        names.remove("Ravi");
        System.out.println(names);
    }
}
