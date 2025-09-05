import java.util.Scanner;

public class Beak_32401 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();
        char[] ch = new char[n];
        ch = s.toCharArray();

        boolean start = false;
        boolean isit_n = false;

        int cnt = 0;

        for (int i = 0; i < n; i++) {
            if (ch[i] == 'A') {
                start = !start;
            }
            if (ch[i] == 'N' && isit_n == true && start == true) {
                isit_n = false;
                start = false;
            } else if (ch[i] == 'N') {
                isit_n = true;
            }
            if (ch[i] == 'A' && start == true && isit_n == true) {
                cnt++;
                isit_n = false;
            }

        }
        System.out.println(cnt);

    }
}
