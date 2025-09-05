import java.util.Scanner;

public class Beak_10250 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int[] arr = new int[t];

        for (int i = 0; i < t; i++) {
            int h = sc.nextInt();
            int w = sc.nextInt();
            int n = sc.nextInt();

            int yy = n%h;
            int ww = n/h;
            if (yy == 0){
                yy = h;
            } else{
                ww++;
            }

            arr[i] = yy*100+ww;
        }
        for (int i = 0; i < t; i++) {
            System.out.println(arr[i]);
        }
    }
}
