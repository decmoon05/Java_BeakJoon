import java.util.Scanner;

public class Beak_2775 {
    static int arr[][] = new int[15][15];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            int k = sc.nextInt();
            int n = sc.nextInt();

            System.out.println(sum(k,n));

        }
    }

    static int sum(int k, int n) {
        if(n == 1) return 1;
        if(k == 0) return n;
        if (arr[k][n] != 0) return arr[k][n]; // 이미 계산된 값

        // 점화식 적용
        arr[k][n] = sum(k, n - 1) + sum(k - 1, n);
        return arr[k][n];
    }
}
