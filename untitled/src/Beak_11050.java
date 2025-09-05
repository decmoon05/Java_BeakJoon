import java.util.Scanner;

public class Beak_11050 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        int n_fact = 1;
        int k_fact = 1;
        int n_k_fact = 1;

        for (int i = 1; i <= n; i++) {
            n_fact *= i;
        }
        for (int i = 1; i <= k; i++) {
            k_fact *= i;
        }
        for (int i = 1; i <= n-k; i++) {
            n_k_fact *= i;
        }

        int result =n_fact/(k_fact*n_k_fact);
        System.out.println(result);
    }
}
