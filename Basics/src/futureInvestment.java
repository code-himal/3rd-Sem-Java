import java.util.Scanner;

public class futureInvestment {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter investment amount: ");
        double investmentAmount = scanner.nextDouble();

        System.out.print("Enter annual interest rate (in %): ");
        double annualInterestRate = scanner.nextDouble();

        System.out.print("Enter number of years: ");
        int numberOfYears = scanner.nextInt();

        double futureInvestmentVal = investmentAmount * Math.pow(1 + (annualInterestRate / 100.0), numberOfYears);

        System.out.printf("Future investment value: %.2f%n", futureInvestmentVal);

        scanner.close();
    }
}


