public class Ex202202567_김영석 {

    public static void f9(int n, int m){
        int gcd = 0;
        if(n>m){
            n = n-m;
            f9(n,m);
        }
        else if(n<m){
            m = m-n;
            f9(n,m);
        } else if (n == m) {
            gcd = m;
            System.out.println(gcd);
        }
    }

    public static void main(String[] args) {
        f9(24,15);
    }
}
