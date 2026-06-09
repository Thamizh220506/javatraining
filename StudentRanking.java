import java.util.*;

public class StudentRanking {
    public static void main(String args[]) {
        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(85);
        marks.add(95);
        marks.add(75);

        Collections.sort(marks, Collections.reverseOrder());

        System.out.println("Top Performers:");
        for(int m : marks)
            System.out.println(m);
    }
}