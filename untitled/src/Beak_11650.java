import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

class Point{
    int x,y;

    public Point(int x, int y){
        this.x = x;
        this.y = y;
    }
    @Override
    public String toString(){
        return x+" "+y;
    }
}

public class Beak_11650 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) {
            points[i] = new Point(sc.nextInt(), sc.nextInt());
        }

        Arrays.sort(points, (p1, p2) -> {
           if(p1.x != p2.x){
               return Integer.compare(p1.x, p2.x);

           }
           return Integer.compare(p1.y, p2.y);
        });
        for (Point p : points) {
            System.out.println(p);
        }
    }


}
