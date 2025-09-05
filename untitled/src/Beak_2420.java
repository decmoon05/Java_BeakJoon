import java.util.Scanner;
import java.lang.Math;

public class Beak_2420 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long a = Long.parseLong(sc.next());
        long b = Long.parseLong(sc.next());

        if(a == b){
            System.out.println(0);
        }else {
            System.out.println(Math.abs(a-b));
        }
    }
}
