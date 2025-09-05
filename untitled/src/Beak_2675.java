import java.util.Scanner;

public class Beak_2675 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        for (int i = 0; i < n; i++) {

            int a = in.nextInt();
            String[] ch = new String[a];
            String st = in.next();
            ch = st.split("");
            for (int j = 0; j < ch.length; j++) {
                for (int k = 0; k < a; k++) {
                    if(ch[j].equals("\\")) {
                        System.out.print("\\");
                    }else{
                        System.out.print(ch[j]);
                    }

                }
            }
        }
    }
}
