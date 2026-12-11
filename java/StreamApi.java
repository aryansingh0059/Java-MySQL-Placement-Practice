// Exercise 50: Stream Api
import java.util.*;

public class StreamApi {
    public static void main(String[] args) throws Exception {
        List<Integer> numbers=List.of(1,2,3,4,5,6);
        System.out.println(numbers.stream().filter(n->n%2==0).map(n->n*n).collect(java.util.stream.Collectors.toList()));
    }
}
