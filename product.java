class Product {
    void price() {
        System.out.println("Price = 1000");
    }
}

class DiscountedProduct extends Product {
    void price() {
        System.out.println("Price = 900");
    }
}

public class product {
    public static void main(String args[]) {
        Product p = new DiscountedProduct();
        p.price();
    }
}