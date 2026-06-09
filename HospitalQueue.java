import java.util.*;

public class HospitalQueue {
    public static void main(String args[]) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(1);
        pq.add(3);
        pq.add(2);

        while(!pq.isEmpty())
            System.out.println("Patient Priority: " + pq.poll());
    }
}