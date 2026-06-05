class Vehicle {
    void display() {
        System.out.println("Vehicle");
    }
}

class Car extends Vehicle {
    void display() {
        System.out.println("Car");
    }
}

public class vehicle {
    public static void main(String args[]) {
        Vehicle v = new Car();
        v.display();
    }
}