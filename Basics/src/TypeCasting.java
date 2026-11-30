import java.util.Scanner;

public class TypeCasting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a ASCII code (0 to 128)");
        int ascii = sc.nextInt();
        char ch = (char)ascii;
        System.out.println(ch);
    }
}
