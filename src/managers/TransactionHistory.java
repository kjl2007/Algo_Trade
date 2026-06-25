package managers;

import models.Transaction;

import java.util.ArrayList;

public class TransactionHistory {

    private ArrayList<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction transaction) {

        transactions.add(transaction);

        System.out.println("Transaction Stored");
    }

    public void displayTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No Transactions Found");
            return;
        }

        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}