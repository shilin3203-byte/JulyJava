package oopstask.pkg;

//Abstract class
abstract class BankAccount {
 protected double balance;

 // Constructor
 BankAccount(double balance) {
     this.balance = balance;
 }

 // Abstract methods
 abstract void deposit(double amount);

 abstract void withdraw(double amount);

 // Method to display balance
 void displayBalance() {
     System.out.println("Current Balance: ₹" + balance);
 }
}

//SavingsAccount class
class SavingsAccount extends BankAccount {

 SavingsAccount(double balance) {
     super(balance);
 }

 @Override
 void deposit(double amount) {
     balance += amount;
     System.out.println("₹" + amount + " deposited into Savings Account.");
 }

 @Override
 void withdraw(double amount) {
     if (amount <= balance) {
         balance -= amount;
         System.out.println("₹" + amount + " withdrawn from Savings Account.");
     } else {
         System.out.println("Insufficient balance in Savings Account.");
     }
 }
}

//CurrentAccount class
class CurrentAccount extends BankAccount {

 CurrentAccount(double balance) {
     super(balance);
 }

 @Override
 void deposit(double amount) {
     balance += amount;
     System.out.println("₹" + amount + " deposited into Current Account.");
 }

 @Override
 void withdraw(double amount) {
     if (amount <= balance + 5000) { // overdraft limit
         balance -= amount;
         System.out.println("₹" + amount + " withdrawn from Current Account.");
     } else {
         System.out.println("Overdraft limit exceeded.");
     }
 }
}

public class Program8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount savings = new SavingsAccount(10000);
        BankAccount current = new CurrentAccount(5000);

        savings.deposit(2000);
        savings.withdraw(3000);
        savings.displayBalance();

        System.out.println();

        current.deposit(1000);
        current.withdraw(8000);
        current.displayBalance();

	}

}
