import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salary = sc.nextDouble();
        int experience = sc.nextInt();

        double bonus;

        if(experience > 5)
            bonus = salary * 20 / 100;
        else
            bonus = salary * 10 / 100;

        System.out.println("Final Salary = " + (salary + bonus));
    }
}