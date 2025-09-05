import java.util.Scanner;

public class Beak_1259 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true) {
            String a = sc.next();
            if(a.equals("0")) break;
            int len = a.length();
            int i = 0;
            for(i = 0; i < len/2; i++) {
                if(a.charAt(i) != a.charAt(len-1-i)) {
                    System.out.println("no");
                    break;
                }
            }

            if(i == len/2) {
                System.out.println("yes");
            }
        }
    }
}
