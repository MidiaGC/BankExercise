package application;

public class Deposit {
	
	private int accountNumber;
	private String name;
	private double depositPrice;
	
	
	public Deposit(int accountNumber, String name) {
		this.accountNumber = accountNumber;
		this.name = name;
	}
	
	
	public Deposit(int accountNumber, String name, double initialDeposit) {
		this.accountNumber = accountNumber;
		this.name = name;
		deposit(initialDeposit);
	}
	
	
	public int getAccountNumber() {
		return accountNumber;
	}


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getDepositPrice() {
		return depositPrice;
	}
	
	public void deposit(double amount) {
		this.depositPrice += amount;
	}
	
	public void removeDeposit(double amount) {
		this.depositPrice  -= amount + 5;
	}
	

	public String toString() {
		return "Account"
		+ " "
		+ accountNumber 
	    + ", "
		+ "Holder: " 
	    + name 
	    + ", " 
	    + "Balance: " 
	    + "$" 
	    + String.format("%.2f", depositPrice);
	}
		
}
