class Book {
    void show() {
        System.out.println("Book");
    }
}

class EBook extends Book {
    void show() {
        System.out.println("EBook");
    }
}

public class book {
    public static void main(String args[]) {
        Book b = new EBook();
        b.show();
    }
}