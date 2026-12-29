package expensetracker;

public class Main {

	public static void main(String[] args) {
		
		
	Expense one = new Expense ("gas", "2026","heating",200);
	Expense two = new Expense ("phone", "2023","bill",10);
	Expense three = new Expense ("water", "2016","plumbing",400);
	
	ExpenseManager manager = new ExpenseManager ();
	
	manager.addExpense(one);
	manager.addExpense(two);
	manager.addExpense(three);

	manager.list(); 
	
		
		
		
		

	}

}
