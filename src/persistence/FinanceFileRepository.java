package persistence;

import model.Account;
import model.Transaction;
import service.FinanceService;
import java.sql.Connection;
import java.sql.DriverManager;

import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

public class FinanceFileRepository {

    private String filePath;

    public FinanceFileRepository(String filePath) {
        this.filePath = filePath;
    }

    public void saveAccounts(ArrayList<Account> accounts) {
        try {
            PrintWriter writer = new PrintWriter(filePath);

            for(Account account : accounts) {
                writer.println("ACCOUNT|" + account.getAccountNumber() + "|" + account.getAccountName());

                for(Transaction transaction : account.getTransactions()) {
                    writer.println("TRANSACTION|" + transaction.getDescription() + "|" + transaction.getAmount() + "|" + transaction.getDate() + "|" + transaction.getType());
                }
            }
            writer.close();
        }
        catch(FileNotFoundException e) {
            System.out.println("Error saving accounts.");
            e.printStackTrace();
        }
    }

    public ArrayList<Account> loadAccounts() {
        ArrayList<Account> accounts = new ArrayList<>();
        Account currentAccount = null;
        try {
            Scanner sc = new Scanner(new File(filePath));
            while(sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split("\\|");

                if(parts[0].equals("ACCOUNT")) {
                    int accountNumber = Integer.parseInt(parts[1]);
                    String accountName = parts[2];
                    Account account = new Account(accountName,accountNumber);
                    accounts.add(account);
                    currentAccount = account;
                }
                if(parts[0].equals("TRANSACTION")) {
                    String description = parts[1];
                    double amount = Double.parseDouble(parts[2]);
                    String date = parts[3];
                    String type = parts[4];

                    Transaction transaction = new Transaction(description, amount, date, type);
                    currentAccount.addTransaction(transaction);
                }

            }
            sc.close();
        }
        catch(FileNotFoundException e) {
            System.out.println("Error loading accounts.");
            e.printStackTrace();
        }

        return accounts;
    }
}
