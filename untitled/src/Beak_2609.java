import java.util.*;

public class Beak_2609 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int p = a,q = b;
        int gcd = 0,lcm = 0;
        int temp =0;

        while(q != 0){
            temp = p % q;
            p = q;
            q = temp;
        }
        gcd = p;
        lcm = a*b/gcd;
        System.out.println(gcd);
        System.out.println(lcm);
    }
}
