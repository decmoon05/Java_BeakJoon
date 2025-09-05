import java.util.Scanner;

public class Beak_14935 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        long sum = 0;
        while (true) {
            long n = s.length();
            String[] arr = new String[s.length()];
            arr = s.split("");

            sum = Integer.parseInt(arr[0]) * n;
            s = String.valueOf(sum);
        }
    }
}
