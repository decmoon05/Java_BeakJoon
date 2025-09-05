import java.util.Scanner;

import static java.rmi.Naming.list;

public class Beak_2577 {
    public static void main(String[] args) {
        int A = 0;
        int B = 0;
        int C = 0;
        long sum = 0;
        String st;
        int zero =0, one=0, two=0, three=0, four=0, five=0, six=0, seven=0, eight=0, nine = 0;


        Scanner sc = new Scanner(System.in);
        A = sc.nextInt();
        B = sc.nextInt();
        C = sc.nextInt();
        sum = A * B * C;
        st = Long.toString(sum);
        String result[] = st.split("");

        for (int i = 0; i < result.length; i++) {
            switch (result[i]) {
                case "0":
                    zero++;
                    break;
                    case "1":
                        one++;
                        break;
                        case "2":
                            two++;
                            break;
                            case "3":
                                three++;
                                break;
                                case "4":
                                    four++;
                                    break;
                                    case "5":
                                        five++;
                                        break;
                                        case "6":
                                            six++;
                                            break;
                                            case "7":
                                                seven++;
                                                break;
                                                case "8":
                                                    eight++;
                                                    break;
                                                    case "9":
                                                        nine++;
                                                        break;
                default:
                    return;
            }
        }
        System.out.println(zero);
        System.out.println(one);
        System.out.println(two);
        System.out.println(three);
        System.out.println(four);
        System.out.println(five);
        System.out.println(six);
        System.out.println(seven);
        System.out.println(eight);
        System.out.println(nine);


    }
}
