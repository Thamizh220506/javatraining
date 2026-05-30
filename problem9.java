import java.util.Scanner;

class atm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance = sc.nextDouble();
        double amount = sc.nextDouble();

        if(amount % 100 == 0 && balance - amount >= 1000)
            System.out.println("Withdrawal Successful");
        else
            System.out.println("Withdrawal Denied");
    }
}