import java.util.Scanner;

public class BudgetApp {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		double totalIncome = 0;
		double totalExpenses = 0;
		boolean running = true;
		
		while (running) {
			System.out.println("\nPersonal Budget App");
			System.out.println("1. Add Income");
			System.out.println("2. Add Expense");
			System.out.println("3. View Summary");
			System.out.println("4. Exit");
			System.out.println("Choose an option:");
			
			int choice = scanner.nextInt();
			
			if (choice == 1) {
				System.out.println("Enter income amount: ");
				double income = scanner.nextDouble();
				
				totalIncome += income;
				
				System.out.println("Income added.");
			} else if (choice == 2) {
				System.out.println("Enter expense amount: ");
				double expense = scanner.nextDouble();
				
				totalExpenses += expense;
				
				System.out.println("Expense added.");
			} else if (choice == 3) {
				double balance = totalIncome - totalExpenses;
				
				System.out.println("\nBudget Summary");
				System.out.println("Total Income: $" + totalIncome);
				System.out.println("Total Expenses: $" + totalExpenses);
				System.out.println("Remaining Balance: $" + balance);
			} else if (choice == 4) {
				running = false;
				System.out.println("Goodbye");
			} else {
				System.out.println("Invalid option. Try again.");
			}
		}
		scanner.close();
	}
}
