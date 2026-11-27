package oopstask.pkg;

class Bank_Account {
    // Private instance variables
    private long account_Number;
    private double balance;

    // Getter for account number
    public long getAccountNumber() {
        return account_Number;
    }

    // Setter for account number
    public void setAccountNumber(long account_Number) {
        this.account_Number = account_Number;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Setter for balance
    public void setBalance(double balance) {
        this.balance = balance;
    }
}

public class SetAndGet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Creating Bank_Account object
        Bank_Account account = new Bank_Account();

        // Setting values using setters
        account.setAccountNumber(1234567890L);
        account.setBalance(50000.75);

        // Displaying values using getters
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Balance: " + account.getBalance());

	}

}
