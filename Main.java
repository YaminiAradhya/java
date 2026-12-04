import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first hexadecimal value: ");
        String a = sc.nextLine();

        System.out.print("Enter second hexadecimal value: ");
        String b = sc.nextLine();

        int num1 = Integer.parseInt(a, 16);
        int num2 = Integer.parseInt(b, 16);

        int result = num1 - num2;

        System.out.println("Subtraction in Decimal = " + result);

        sc.close();
    }
}