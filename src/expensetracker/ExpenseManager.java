package expensetracker;

import java.util.ArrayList;

public class ExpenseManager {

	private ArrayList<Expense> expenses = new ArrayList<>();

	public void addExpense(Expense e) {
		expenses.add(e);
	}

	public void list() {
		for (int i = 0; i < expenses.size(); i++) {
			System.out.println(expenses.get(i));
		}
	}

}
