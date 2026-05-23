public class CurrentAccount extends Account{
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolderName, Customer customer, double balance, double overdraftLimit) {
        super(accountNumber, accountHolderName, balance, customer);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() + overdraftLimit >= amount) {
            setBalance(getBalance() - amount);
        } else {
            System.out.println("Withdrawal exceeds overdraft limit.");
        }
    }

    @Override
    public void displayAccountDetails() {
        super.printAccountDetails();
        System.out.println("Overdraft Limit: " + overdraftLimit);

    }

    @Override
    public void calculateInterest() {
        // Current accounts typically do not earn interest, so this method can be left empty or can display a message.
        System.out.println("Current accounts do not earn interest.");
    }
}
