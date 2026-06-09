import java.util.*;

public class CustomerSupport {
    public static void main(String args[]) {
        PriorityQueue<String> pq = new PriorityQueue<>();

        pq.add("Ticket3");
        pq.add("Ticket1");
        pq.add("Ticket2");

        while(!pq.isEmpty())
            System.out.println(pq.poll());
    }
}