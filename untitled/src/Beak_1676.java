import java.util.Scanner;

public class Beak_1676 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();

        int countOfZeros = 0;

        while (n >= 5) {
            countOfZeros += n / 5;
            n /= 5;
        }

        System.out.println(countOfZeros);
    }
}
