import java.util.Scanner;

class Person{
    int weight;
    int height;

    public Person(int weight, int height){
        this.weight = weight;
        this.height = height;
    }
}

public class Beak_7568 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Person[] people = new Person[n];

        for(int i = 0; i < n; i++){
            people[i] = new Person(sc.nextInt(), sc.nextInt());
        }

        for (int i = 0; i < n; i++) {
            int rank = 1;


            for (int j = 0; j < n; j++) {
                if (i == j) continue;

                if (people[j].weight > people[i].weight && people[j].height > people[i].height) {
                    rank++;
                }
            }
            System.out.println(rank);
        }
        sc.close();
    }
}
