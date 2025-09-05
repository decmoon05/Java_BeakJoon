import java.util.*;
import java.io.*;
import java.math.*;
import java.util.regex.*;
import java.util.stream.*;


public class Beak_1152 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String[] words = s.trim().split(" ");
        int a = words.length;
        if(s.isEmpty()) {
            System.out.println(0);
            return;
        }
        System.out.println(a);
    }
}
