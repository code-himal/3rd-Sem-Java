
import java.util.Scanner;

public class Marks {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();

        if (marks >= 0 && marks <= 40) {
            System.out.println("Grade: F");
            System.out.println("Description: Fail");
        }
        else if (marks >= 41 && marks <= 49) {
            System.out.println("Grade: F+");
            System.out.println("Description: Marginal Fail");
        }
        else if (marks >= 50 && marks <= 54) {
            System.out.println("Grade: D");
            System.out.println("Description: Pass");
        }
        else if (marks >= 55 && marks <= 64) {
            System.out.println("Grade: C");
            System.out.println("Description: Credit");
        }
        else if (marks >= 65 && marks <= 69) {
            System.out.println("Grade: B");
            System.out.println("Description: Credit");
        }
        else if (marks >= 70 && marks <= 74) {
            System.out.println("Grade: B+");
            System.out.println("Description: Distinction");
        }
        else if (marks >= 75 && marks <= 79) {
            System.out.println("Grade: A");
            System.out.println("Description: Distinction");
        }
        else if (marks >= 80 && marks <= 100) {
            System.out.println("Grade: A+");
            System.out.println("Description: Distinction");
        }
        else {
            System.out.println("Invalid marks!");
        }

        sc.close();
    }
}
