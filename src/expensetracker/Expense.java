package expensetracker;

public class Expense {

	private String category;
	private String date;
	private String description;
	private double amount;

	public Expense(String category, String date, String description, double amount) {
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
	
	public double getAmount() {
		return amount;
	}
	
	@Override
	public String toString() {
		return category + ", " + date+ ", " + description + ", " + amount; 
	}
	
	
	}
