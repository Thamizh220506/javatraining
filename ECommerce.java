class Product
{
    void discount()
    {
        System.out.println("Product Discount");
    }
}

class Electronics extends Product
{
    void discount()
    {
        System.out.println("Electronics Discount = 10%");
    }
}

class Clothing extends Product
{
    void discount()
    {
        System.out.println("Clothing Discount = 20%");
    }
}

class Grocery extends Product
{
    void discount()
    {
        System.out.println("Grocery Discount = 5%");
    }
}

public class ECommerce
{
    public static void main(String args[])
    {
        Product p;

        p = new Electronics();
        p.discount();

        p = new Clothing();
        p.discount();

        p = new Grocery();
        p.discount();
    }
}