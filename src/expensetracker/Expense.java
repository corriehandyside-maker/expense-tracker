package expensetracker;

public class Expense {

	private String category;
	private String date;
	private String description;
	private String amount;

	public Expense(String category, String date, String description, String amount) {
		this.category = category;
		this.date = date;
		this.description = description;
		this.amount = amount;
	}

	public String getCategory() {
		return category;
	}
	
	public String getDate() {
		return date;
	}
	
	public String getDescription() {
			return description;
	}
	
	public String getAmount() {
		return amount;
	}
	
	
	}
