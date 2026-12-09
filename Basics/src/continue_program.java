import java.util.Scanner;

public class continue_program {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.println("Program is running");
            System.out.println("Do you want to continue? (Yes/No): ");
            choice = sc.nextLine();
        }
        while (choice.equalsIgnoreCase("Yes"));
        System.out.println("Program ended");
    }
}
