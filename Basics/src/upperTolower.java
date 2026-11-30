import java.util.Scanner;

public class upperTolower {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an uppercase letter");
        char ch = sc.next().charAt(0);
        char lower= Character.toLowerCase(ch);
        System.out.println("lowercase: "+lower);
    }
}
