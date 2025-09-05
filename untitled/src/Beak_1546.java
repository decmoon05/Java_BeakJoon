import java.util.*;

public class Beak_1546 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        double arr[] = new double[n];
        for(int i = 0;i < n;i++){
            arr[i] = in.nextInt();
        }
        Arrays.sort(arr);

        double high_score = arr[n-1];
        for(int i = 0;i < n;i++){
            arr[i] = arr[i]/high_score*100;
        }

        double sum = 0;
        for(int i = 0;i < n;i++){
            sum += arr[i];
        }
        System.out.println(sum/n);
    }
}
