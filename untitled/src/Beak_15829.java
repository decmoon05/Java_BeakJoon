import java.util.Scanner;

public class Beak_15829 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();

        long M = 1234567891L;
        long hashValue = 0;
        long r_power = 1;
        int r = 31;

        for (int i = 0; i < n; i++) {
            long charNumericValue = (s.charAt(i) - 'a') + 1;
            long term = (charNumericValue * r_power) % M;
            hashValue = (hashValue + term) % M;
            r_power = (r_power * r) % M;
        }

        System.out.println(hashValue);

        sc.close();
    }
}