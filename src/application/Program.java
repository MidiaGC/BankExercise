package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Deposit;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Deposit deposit;
			
		System.out.print("Enter account number: ");
		int accountNumber = sc.nextInt();
		sc.nextLine();
		System.out.print("Enther the account holder: ");
		String name = sc.nextLine();
		System.out.print("Is there a initial value to deposit? y/n");
		char response = sc.next().charAt(0);
				
		if (response == 'y') {
			System.out.print("Enter initial deposit value: ");
			double initialDeposit = sc.nextDouble();
			
			deposit = new Deposit(accountNumber, name, initialDeposit);
		}
		else {
			deposit = new Deposit(accountNumber, name);
		}
		
	
		System.out.print("Account data: ");
		System.out.println(deposit);
		
		System.out.print("");
		System.out.print("Enter a deposit value: ");
		deposit.deposit(sc.nextDouble());
		System.out.print("Updated account: ");
		System.out.println(deposit);
		
		System.out.print("");
		System.out.print("Enter a withdraw value here: ");
		deposit.removeDeposit(sc.nextDouble());
		System.out.print("Updated account: ");
		System.out.println(deposit);
		
		
		sc.close();
	}

}
