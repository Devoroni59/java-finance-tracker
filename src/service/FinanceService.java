package service;

import model.Transaction;
import model.Account;
import java.util.ArrayList;

public class FinanceService {

    private ArrayList<Account> accounts;
    private int nextAccountNumber;

    public FinanceService() {
        this.accounts = new ArrayList<>();
        nextAccountNumber = 1001;
    }

    public FinanceService(ArrayList<Account> accounts) {
        this.accounts = accounts;
        int max = 1000;

        for(Account account : accounts) {
            if(account.getAccountNumber()>max) {
                max = account.getAccountNumber();
            }
        }

        nextAccountNumber = max + 1;
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public Account addAccount(String accountName) {
        Account account = new Account(accountName, nextAccountNumber);

        accounts.add(account);

        nextAccountNumber++;

        return account;
    }

    public Account findAccountByNumber(int accountNumber) {

        for(Account account : accounts) {
            if(account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }

    public boolean addTransactionToAccount(int accountNumber, Transaction transaction) {
        Account account = findAccountByNumber(accountNumber);

        if (account == null) {
            return false;
        }

        account.addTransaction(transaction);
        return true;
    }

    public ArrayList<Transaction> getAccountTransactions(int accountNumber) {
        Account account = findAccountByNumber(accountNumber);

        if(account == null) {
            return null;
        }

        return account.getTransactions();

    }

    public void printAccountSummary(int accountNumber) {
        Account account = findAccountByNumber(accountNumber);

        if(account == null) {
            return;
        }

        System.out.println("model.Account Summary");
        System.out.println("----------------------");
        System.out.println("model.Account Name: " + account.getAccountName());
        System.out.println("model.Account Number: " + account.getAccountNumber());
        System.out.printf("Total Income: $%.2f%n", account.calculateTotalIncome());
        System.out.printf("Total Expenses: $%.2f%n", account.calculateTotalExpenses());
        System.out.printf("Balance: $%.2f%n", account.calculateBalance());
    }
}
