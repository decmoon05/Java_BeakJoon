import java.util.Scanner;

public class Beak_1816 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            long a = sc.nextLong();
            for (int j = 2; j < 1000000; j++) {
                if(a%j ==0){
                    System.out.print("NO");
                    break;
                }
                if((long)j*j>1000000){
                    break;
                }
            }
            System.out.print("YES");
        }
    }
}
