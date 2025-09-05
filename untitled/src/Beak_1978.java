import java.util.ArrayList;
import java.util.Scanner;

public class Beak_1978 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int count = 0;
        boolean not_Sosu = false;

        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();
            if(a == 1){
                continue;
            }
            for (int j = 2; j < a; j++) {
                if(a%j == 0){
                    not_Sosu = true;
                }
            }
            if(not_Sosu == false){
                count++;
            }
            not_Sosu = false;
        }
        System.out.println(count);


    }
}
