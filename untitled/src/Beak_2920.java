import java.util.*;

public class Beak_2920 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String st = in.nextLine();
        String[] words = st.split(" ");
        String[] copy = words.clone();
        String[] copy2 = words.clone();

        Arrays.sort(copy);
        Arrays.sort(copy2, Collections.reverseOrder());

        if (Arrays.equals(words, copy)) {
            System.out.println("ascending");
        } else if (Arrays.equals(words, copy2)) {
            System.out.println("descending");
        } else {
            System.out.println("mixed");
        }
    }
}

