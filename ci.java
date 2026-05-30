import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double principal = sc.nextDouble();
        double rate = sc.nextDouble();
        int years = sc.nextInt();

        double amount = principal * Math.pow((1 + rate / 100), years);

        System.out.println("Final Amount = " + amount);
    }
}