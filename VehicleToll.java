class Vehicle
{
    void toll()
    {
        System.out.println("Vehicle Toll");
    }
}

class Car extends Vehicle
{
    void toll()
    {
        System.out.println("Car Toll = 100");
    }
}

class Bus extends Vehicle
{
    void toll()
    {
        System.out.println("Bus Toll = 200");
    }
}

class Truck extends Vehicle
{
    void toll()
    {
        System.out.println("Truck Toll = 300");
    }
}

public class VehicleToll
{
    public static void main(String args[])
    {
        Vehicle v;

        v = new Car();
        v.toll();

        v = new Bus();
        v.toll();

        v = new Truck();
        v.toll();
    }
}