import java.util.Scanner;

public class Beak_30802 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextInt();
        long s = sc.nextInt();
        long m = sc.nextInt();
        long l = sc.nextInt();
        long xl = sc.nextInt();
        long xxl = sc.nextInt();
        long xxxl = sc.nextInt();
        long t = sc.nextInt();
        long p = sc.nextInt();

        long t_mukkum = 0;

        t_mukkum += cal(s,t);
        t_mukkum += cal(m,t);
        t_mukkum += cal(l,t);
        t_mukkum += cal(xl,t);
        t_mukkum += cal(xxl,t);
        t_mukkum += cal(xxxl,t);

        System.out.println(t_mukkum);

        System.out.println(n/p + " "+ n%p);




    }
    public static long cal(long siz, long t) {
        long sum = 0;
        if (siz == 0) {
            // 아무 동작도 하지 않음
        } else if (siz % t > 0) {
            sum += siz / t + 1;
        } else {
            sum += siz / t;
        }
        return sum;
    }

}
