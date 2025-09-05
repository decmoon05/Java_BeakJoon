import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class Beak_2108 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int mid = (n - 1) / 2;
        int sum = 0;
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            list.add(num);
            sum += num;
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        list2.addAll(list);
        Collections.sort(list2);

        // 최빈값 처리
        int maxFreq = 0;
        ArrayList<Integer> modes = new ArrayList<>();

        for (int key : freq.keySet()) {
            int count = freq.get(key);
            if (count > maxFreq) {
                maxFreq = count;
                modes.clear();
                modes.add(key);
            } else if (count == maxFreq) {
                modes.add(key);
            }
        }

        Collections.sort(modes);
        int modeResult = (modes.size() > 1) ? modes.get(1) : modes.get(0);

        // 출력
        System.out.println(Math.round((double) sum / n)); // 산술평균 (반올림)
        System.out.println(list2.get(mid));               // 중앙값
        System.out.println(modeResult);                   // 최빈값
        System.out.println(list2.get(n - 1) - list2.get(0)); // 범위
    }
}
