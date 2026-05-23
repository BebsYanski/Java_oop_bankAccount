public class Main {
    public static void main(String[] args) {
        // Create a customer
        Customer customer = new Customer("John Doe", "john.doe@example.com", "123-456-7890");
        Customer customer2 = new Customer("Jane Smith", "jane.smith@example.com", "098-765-4321");
        // Create a bank
        Bank bank = new Bank("ABC Bank", "123 Main St");
        Bank bank2 = new Bank("XYZ Bank", "456 Elm St");
        // Add the customer to the bank
        bank.addCustomer(customer);
        bank.addCustomer(customer2);
        // Create a savings account for the customer
        Account savingsAccount = bank.createSavingsAccount(customer, 1000.0);
        // Create a current account for the customer
        Account currentAccount = bank.createCurrentAccount(customer, 500.0);
        // Display account details        savingsAccount.displayAccountDetails();
        currentAccount.displayAccountDetails();
        // Perform some transactions
        savingsAccount.deposit(200.0);
        savingsAccount.withdraw(50.0);
        currentAccount.deposit(300.0);
        currentAccount.withdraw(100.0);
        // Display account details after transactions
        savingsAccount.displayAccountDetails();
        currentAccount.displayAccountDetails();
    }
}
