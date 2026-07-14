package model;

import java.util.ArrayList;

public class Account {

    private String accountName;
    private int accountNumber;
    private ArrayList<Transaction> transactions;

    public Account(String accountName, int accountNumber) {
        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.transactions = new ArrayList<>();
    }

    public String getAccountName() {
        return accountName;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void addTransaction(Transaction transaction) {

        transactions.add(transaction);

    }

    public double calculateTotalIncome() {

        double totalIncome = 0;

        for(Transaction transaction: transactions) {
            if(transaction.getType().equalsIgnoreCase("income")) {
                totalIncome += transaction.getAmount();
            }
        }
        return totalIncome;
    }

    public double calculateTotalExpenses() {
        double totalExpenses = 0;

        for(Transaction transaction: transactions) {
            if(transaction.getType().equalsIgnoreCase("expense")) {
                totalExpenses += transaction.getAmount();
            }
        }
        return totalExpenses;
    }

    public double calculateBalance() {

        return calculateTotalIncome() - calculateTotalExpenses();

    }

    public ArrayList<Transaction> getTransactions() {

        return transactions;

    }

}
