import java.util.*;

public class ProductInventory {
    public static void main(String args[]) {
        ArrayList<String> products = new ArrayList<>();

        products.add("Mouse");
        products.add("Keyboard");
        products.add("Monitor");

        Collections.sort(products);

        System.out.println(products);
    }
}