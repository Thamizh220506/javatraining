import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double amount = sc.nextDouble();

        if(amount > 5000)
            amount = amount - (amount * 20 / 100);
        else if(amount > 2000)
            amount = amount - (amount * 10 / 100);

        System.out.println("Payable Amount = " + amount);
    }
}