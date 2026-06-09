import java.util.*;

public class BrowserHistory {
    public static void main(String args[]) {
        Stack<String> s = new Stack<>();

        s.push("Google");
        s.push("YouTube");
        s.push("LeetCode");

        System.out.println("Current: " + s.pop());
        System.out.println("Back To: " + s.peek());
    }
}