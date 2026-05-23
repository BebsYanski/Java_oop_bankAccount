import java.util.Date;

public class Transaction {
    private String transactionId;
    private TransactionType type;
    private double amount;
    private Date date;
    private String description;

    public Transaction(TransactionType type, double amount, String description) {        this.transactionId = java.util.UUID.randomUUID().toString(); // Generate a unique transaction ID
        this.type = type;
        this.amount = amount;
        this.date = new Date();
        this.description = description;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public TransactionType getType() {
        return type;
    }


    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public Date getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId='" + transactionId + '\'' +
                ", type=" + type +
                ", amount=" + amount +
                ", date='" + date + '\'' +
                '}';
    }
}
