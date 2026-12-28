package expensetracker;

import java.util.ArrayList;

public class ExpenseManager {
	
	
	private ArrayList <Expense> expenses = new ArrayList<>();
	
	public Expense addExpense(Expense e, void) {
		expenses.add(e);
	}
}
