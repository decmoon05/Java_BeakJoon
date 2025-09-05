import java.util.*;

public class Beak_3052 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        List<Integer> left = new ArrayList<>();

        while (sc.hasNextInt()) {
            list.add(sc.nextInt());
        }
        for (int i = 0; i < list.size(); i++) {
            left.add(list.get(i)%42);
        }
        Set<Integer> set = new HashSet<>(left);
        int i = set.size();
        System.out.println(i);
    }
}
