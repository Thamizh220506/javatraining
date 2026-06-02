import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[][]={{1,2,3},{4,5,6}};

        for(int i=0;i<a.length;i++) {
            int sum=0;
            for(int j=0;j<a[i].length;j++)
                sum+=a[i][j];

            System.out.println(sum);
        }
    }
}