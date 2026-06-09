class FoodItem
{
    void bill()
    {
        System.out.println("Food Bill");
    }
}

class Pizza extends FoodItem
{
    void bill()
    {
        System.out.println("Pizza Bill = 500");
    }
}

class Burger extends FoodItem
{
    void bill()
    {
        System.out.println("Burger Bill = 250");
    }
}

public class FoodDelivery
{
    public static void main(String args[])
    {
        FoodItem f;

        f = new Pizza();
        f.bill();

        f = new Burger();
        f.bill();
    }
}