import java.util.List;

public abstract class Account {

    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private Customer customer;
    private List<Transaction> transactionHistory;

//    Constructor
    protected Account(String accountNumber, String accountHolderName, double balance, Customer customer) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.customer = customer;
    }

//    common methods for both CurrentAccount and SavingsAccount
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            // Add transaction to history
            transactionHistory.add(new Transaction("Deposit", amount));
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            // Add transaction to history
            transactionHistory.add(new Transaction("Withdrawal", amount));
        }
    }

    public void transfer(Account toAccount, double amount) {
        if (amount > 0 && amount <= balance) {
            this.withdraw(amount);
            toAccount.deposit(amount);
            // Add transaction to history
            transactionHistory.add(new Transaction("Transfer to " + toAccount.getAccountNumber(), amount));
        }
    }

//    Abstract method to be implemented by subclasses
    public abstract void displayAccountDetails();
    public abstract void calculateInterest();
}
