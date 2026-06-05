class Ticket {
    void fare() {
        System.out.println("Fare = 150");
    }
}

class MovieTicket extends Ticket {
    void fare() {
        System.out.println("Fare = 180");
    }
}

public class ticket {
    public static void main(String args[]) {
        Ticket t = new MovieTicket();
        t.fare();
    }
}