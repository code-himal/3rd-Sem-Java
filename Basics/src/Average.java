import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of subject 1: ");
        int sub1 = sc.nextInt();

        System.out.print("Enter marks of subject 2: ");
        int sub2 = sc.nextInt();

        System.out.print("Enter marks of subject 3: ");
        int sub3 = sc.nextInt();

        int sum = sub1 + sub2 + sub3;
        double average = (double) sum / 3;

        System.out.printf("The average is %.2f", average);

        sc.close();
    }
}