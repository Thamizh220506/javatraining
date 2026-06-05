class Shape {
    void area() {
        System.out.println("Area");
    }
}

class Circle extends Shape {
    void area() {
        System.out.println("Area = 153.86");
    }
}

public class shape {
    public static void main(String args[]) {
        Shape s = new Circle();
        s.area();
    }
}