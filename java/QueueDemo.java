// Exercise 41: Queue Demo
import java.util.*;

public class QueueDemo {
    public static void main(String[] args) throws Exception {
        Queue<String> queue=new ArrayDeque<>();
        queue.offer("Ticket-1");
        queue.offer("Ticket-2");
        System.out.println(queue.poll());
        System.out.println(queue.peek());
    }
}
