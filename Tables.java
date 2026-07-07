import java.util.Scanner;

public class Tables {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the table number: ");
        int n = sc.nextInt();

        System.out.print("Enter the bottom of the table: ");
        int b = sc.nextInt();

        for (int i = 1; i <= b; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        sc.close();
    }
}