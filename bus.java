import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int seats = sc.nextInt();

        while(seats > 0) {
            System.out.println("Seat Booked");
            seats--;
        }

        System.out.println("Booking Closed");
    }
}