public class SavingsAccount extends Account{
    private double interestRate;
    public SavingsAccount(String accountNumber, String accountHolderName, Customer customer, double balance) {
        super(accountNumber, accountHolderName, balance, customer);
        this.interestRate = 4.5; // Default interest rate
    }
    public double getInterestRate() {
        return interestRate;
    }
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
    @Override
    public void displayAccountDetails() {
        super.printAccountDetails();
        System.out.println("Interest Rate: " + interestRate);
    }

    @Override
    public void calculateInterest() {
        double interest = getBalance() * interestRate/100;
        setBalanceAfterInterest(interest);
    }
}
