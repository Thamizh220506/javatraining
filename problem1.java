import java.util.Scanner;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        String firstName = sc.next();
        String lastName = sc.next();

        System.out.println(firstName + " " + lastName);
    }
}