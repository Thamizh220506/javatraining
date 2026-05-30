import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();

        if(age < 5)
            System.out.println("Free Entry");
        else if(age <= 18)
            System.out.println("Child Ticket - Rs.100");
        else
            System.out.println("Adult Ticket - Rs.200");
    }
}