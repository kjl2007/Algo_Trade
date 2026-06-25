package models;

public class Transaction {

    private int transactionId;
    private String stockSymbol;
    private int quantity;
    private double amount;

    public Transaction(int transactionId, String stockSymbol,
                       int quantity, double amount) {

        this.transactionId = transactionId;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Transaction ID: " + transactionId +
                ", Stock: " + stockSymbol +
                ", Quantity: " + quantity +
                ", Amount: " + amount;
    }
}