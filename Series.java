import java.util.Scanner;
-
class Series {
    Series() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        for (int i = 1; i <= 5; i++) {
            System.out.print(Math.pow(x, i) + " ");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Series s = new Series();
    }
}