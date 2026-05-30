import java.util.Scanner;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        double radius = sc.nextDouble();

        double circumference = 2 * 3.14 * radius;

        System.out.println(circumference);
    }
}