// Exercise 40: Stack Demo
import java.util.*;

public class StackDemo {
    public static void main(String[] args) throws Exception {
        Deque<Integer> stack=new ArrayDeque<>();
        stack.push(10);
        stack.push(20);
        System.out.println(stack.pop());
        System.out.println(stack.peek());
    }
}
