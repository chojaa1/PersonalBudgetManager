import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("====== Hello, Welcome to the Personal Budget Manager app ======");

        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter your name: ");
        String name = sc.nextLine();

        System.out.println("Please enter your age: ");
        int age = sc.nextInt();

        System.out.println("Enter your monthly income:");
        double monthlyIncome = sc.nextDouble();

        System.out.println("Enter your rent expense: ");
        double rentExpense = sc.nextDouble();

        System.out.println("Enter your food expense: ");
        double foodExpense = sc.nextDouble();

        System.out.println("Enter your entertainment expense: ");
        double entertainmentExpense = sc.nextDouble();
        sc.nextLine();

        System.out.println("Do you have bonus income? (yes/no): ");
        String bonus = sc.nextLine();

        double bonusAmount = 0;
        if (bonus.equalsIgnoreCase("yes")) {
            System.out.println("Enter bonus amount: ");
            bonusAmount = sc.nextDouble();
            sc.nextLine();
        }

        double totalIncome = monthlyIncome + bonusAmount;
        double totalExpenses = calculateTotalExpenses(rentExpense, foodExpense, entertainmentExpense);
        System.out.println("Total expenses: " + totalExpenses);

        double totalSavings = calculateTotalSavings(totalIncome, totalExpenses);
        System.out.println("Total savings: " + totalSavings);

        int savingsPercentage = (int) Math.round(calculateSavingsPercentage(totalIncome, totalSavings));
        System.out.println("Savings percentage: " + savingsPercentage + "%");

        if (savingsPercentage >= 30)
            System.out.println("You are saving well!");
        else if (savingsPercentage >= 10)
            System.out.println("You are okay, but try to save more");
        else
            System.out.println("You need to cut expenses");

        System.out.println("\nChoose a financial tip:");
        System.out.println("1 - Save 10% of income");
        System.out.println("2 - Track expenses daily");
        System.out.println("3 - Avoid unnecessary subscriptions");

        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> System.out.println("Financial tip: Save 10% of your income every month");
            case 2 -> System.out.println("Tip: Track your expenses daily");
            case 3 -> System.out.println("Tip: Avoid unnecessary subscriptions");
            default -> System.out.println("Invalid choice, no tip available");
        }
    }

    public static double calculateTotalExpenses(double a, double b, double c) {
        return a + b + c;
    }

    public static double calculateTotalSavings(double totalIncome, double totalExpenses) {
        return totalIncome - totalExpenses;
    }

    public static double calculateSavingsPercentage(double totalIncome, double totalSavings) {
        return totalSavings * 100 / totalIncome;
    }
}
