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

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            // Add transaction to history
            transactionHistory.add(new Transaction(TransactionType.DEPOSIT, amount, "Deposit"));
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            // Add transaction to history
            transactionHistory.add(new Transaction(TransactionType.WITHDRAWAL, amount, "Withdrawal"));
        }
    }

    public void transfer(Account toAccount, double amount) {
        if (amount > 0 && amount <= balance) {
            this.withdraw(amount);
            toAccount.deposit(amount);
            // Add transaction to history
            transactionHistory.add(new Transaction(TransactionType.TRANSFER, amount, "Transfer to " + toAccount.getAccountNumber()));
        }
    }

//    Abstract method to be implemented by subclasses
    public abstract void displayAccountDetails();
    public abstract void calculateInterest();

//    Getters and Setters

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    public void setTransactionHistory(List<Transaction> transactionHistory) {
        this.transactionHistory = transactionHistory;
    }
    public void addTransaction(Transaction transaction) {
        this.transactionHistory.add(transaction);
    }
    public void printTransactionHistory() {
        for (Transaction transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }

    public void printAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println("Customer Name: " + customer.getName());
    }

    public void printAccountSummary() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }

    public void setBalanceAfterInterest(double interest) {
        this.balance += interest;
    }

}
