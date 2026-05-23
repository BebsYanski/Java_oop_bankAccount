import java.util.List;

public class Bank {
    private String name;
    private String address;
    private List<Customer> customers;
    private List<Account> accounts;

    public Bank(String name, String address) {
        this.name = name;
        this.address = address;
        this.customers = new java.util.ArrayList<>();
        this.accounts = new java.util.ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public List<Account> showAllAccounts() {
        return accounts;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public Account createSavingsAccount(Customer customer, double initialBalance) {
        SavingsAccount savingsAccount = new SavingsAccount(customer, initialBalance);
        addAccount(savingsAccount);
        return savingsAccount;
    }

    public Account createCurrentAccount(Customer customer, double initialBalance) {
        CurrentAccount currentAccount = new CurrentAccount(customer, initialBalance);
        addAccount(currentAccount);
        return currentAccount;
    }

    public Account findAccountByNumber(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null; // Account not found
    }
}
