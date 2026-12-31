package expensetracker;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		Expense one = new Expense("gas", "2026", "heating", 200);
//		Expense two = new Expense("phone", "2023", "bill", 10);
//		Expense three = new Expense("water", "2016", "plumbing", 400);

		ExpenseManager manager = new ExpenseManager();

		manager.addExpense(one);
//		manager.addExpense(two);
//		manager.addExpense(three);

		manager.list();

		while (true) {
			System.out.println("Add an Expense?(enter 1)\nView all Expenses?(enter 2)\nTo Quit(enter 0) ");
			String menuText = scanner.nextLine();
			try {
				int input = Integer.parseInt(menuText);
				if (input == 1) {
					System.out.println("Enter Category");
					String category = scanner.nextLine();
					System.out.println("Enter Date");
					String date = scanner.nextLine();
					System.out.println("Enter Description");
					String description = scanner.nextLine();
					double amount = getAmount(scanner);
					Expense newExpense = new Expense(category, date, description, amount);
					manager.addExpense(newExpense);
				} else if (input == 2) {
					manager.list();
				} else if (input == 0) {
					break;
				} else
					System.out.println("Error:\nPlease Enter 1, 2 or 0\n");
			} catch (NumberFormatException e) {
				System.out.println("Error:\nPlease Enter 1, 2 or 0\n");
			}

		}
	}

	static double getAmount(Scanner scanner) {
		while (true) {
			System.out.println("Enter Amount");
			String amountText = scanner.nextLine();
			double amount = Double.parseDouble(amountText);

			try {

				if (amount > 0) {
					return amount;
				}
				System.out.println("Error:\nust be positive number");

			} catch (NumberFormatException e) {
				System.out.println("Thats not a number");
			}

		}
	}
}
