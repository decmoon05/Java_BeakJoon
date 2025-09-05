import java.util.*;

public class Beak_1181 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashSet<String> set = new HashSet<>();


        for (int i = 0; i < n; i++) {
            set.add(sc.nextLine());
        }
        List<String> list = new ArrayList<>(set);

        Collections.sort(list, (a, b) -> {
            if (a.length() != b.length()) {
                return Integer.compare(a.length(), b.length());
            }
            return a.compareTo(b);
        });
        for (String word : list) {
            System.out.println(word);
        }
    }
}
