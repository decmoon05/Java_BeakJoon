public class Ex01 {

    public static int x(int n){
        if (n == 1) return 1;
        return x(n-1) + 2*n - 1;
    }

    public static void f(int n){
        System.out.print(n);
        if(n>0){
            f(n-1);
        }
    }

    public static void f2(int n){
        if(n>0){
            f2(n-1);
        }
        System.out.print(n);
    }

    public static void f3(int n){
        int r = n%2;
        System.out.print("*");
        if(n>=2){
            f3(n/2);
        }
        System.out.printf("%d", r);
    }

    public static int f4(String s, int last){

        if(last<0){
            return 0;
        }
        if(s.charAt(last) == '0'){
            return 2*f4(s,last-1);
        }
        return 1+2*f4(s,last-1);
    }

    public static void f5(int n, int i){
        System.out.print(i+ " ");
        if(n==1){
            return;
        }
        f5(n-1, i+1);
    }
    public static void f6(int n,int sum){
        sum += n;
        if (n == 0){
            System.out.println(sum);
            return;
        }
        f6(n-1,sum);
    }

    public static int f7(long n){
        int size = 0;
        if(n != 0){
            size += 1+f7(n/10);
        }
        return size;
    }

    public static long f8(long n){
        long size = 0;
        if(n != 0){
            size += n%10 + f8(n/10);
        }
        return size;
    }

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
        Ex01 e = new Ex01();
        f9(24,15);
        /*스테틱은 호출 없어도됨*/

    }
}
