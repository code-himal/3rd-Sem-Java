import java.util.Scanner;

public class FeetToMeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter value in feet");
        double feet = input.nextDouble();
        System.out.println(feet);
        double meter = feet * 0.0305;
        System.out.println("Meters Value is "+meter);
    }
}

