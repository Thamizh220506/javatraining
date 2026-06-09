import java.util.*;

public class TextEditor {
    public static void main(String args[]) {
        Stack<String> s = new Stack<>();

        s.push("Hello");
        s.push("Hello Java");

        System.out.println("Undo: " + s.pop());
        System.out.println("Current: " + s.peek());
    }
}