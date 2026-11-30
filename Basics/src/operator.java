import java.util.Scanner;

public class operator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter A: ");
        int A = sc.nextInt();

        System.out.print("Enter B: ");
        int B = sc.nextInt();

        System.out.println((A>B) && (A==30));
        System.out.println((A<B) || (A==50));
        System.out.println(A!=B);
        System.out.println(!(A==B));
    }
}
