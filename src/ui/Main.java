package ui;

import service.FinanceService;
import model.Transaction;
import model.Account;
import persistence.FinanceFileRepository;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static int getValidMenuChoice(Scanner sc) {

        System.out.print("Please select a menu option: ");

        while (true) {

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please try again.");
                sc.nextLine();
                System.out.print("Please select a menu option: ");
                continue;
            }
            int input = sc.nextInt();
            sc.nextLine();

            if (input > 5 || input < 1) {
                System.out.println("Invalid input. Please try again.");
                System.out.print("Please select a menu option: ");
                continue;
            }
            return input;
        }
    }

    public static double getValidDouble(Scanner sc) {

        while (true) {

            if (!sc.hasNextDouble()) {
                System.out.println("Invalid input. Please try again.");
                sc.nextLine();
                System.out.print("Please enter an amount: ");
                continue;
            }
            double input = sc.nextDouble();
            sc.nextLine();
            if (input <= 0) {
                System.out.println("Invalid input. Please try again.");
                System.out.print("Please enter an amount: ");
                continue;
            }
            return input;
        }
    }

    public static String getValidType(Scanner sc) {

        while (true) {
            String input = sc.nextLine().trim();

            if (!(input.equalsIgnoreCase("income") || input.equalsIgnoreCase("expense"))) {
                System.out.println("Invalid input. Please try again.");
                System.out.print("Please enter a type: ");
                continue;
            }
            return input;
        }
    }

    public static void createAccount(FinanceService service, FinanceFileRepository repository, Scanner sc) {
        System.out.println("Please enter a name for the account: ");
        String accountName = sc.nextLine();

        Account account = service.addAccount(accountName);

        repository.saveAccounts(service.getAccounts());

        System.out.println("model.Account created successfully.");
        System.out.println("model.Account Number: " + account.getAccountNumber());
    }

    public static void addTransaction(FinanceService service, FinanceFileRepository repository, Scanner sc) {
        System.out.print("Please enter the account number: ");
        int accountNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Please enter a description: ");
        String description = sc.nextLine();

        System.out.print("Please enter an amount: ");
        double amount = getValidDouble(sc);

        System.out.print("Please enter a date: ");
        String date = sc.nextLine();

        System.out.print("Please enter a type: ");
        String type = getValidType(sc);

        Transaction transaction = new Transaction(description, amount, date, type);

        boolean added = service.addTransactionToAccount(accountNumber, transaction);

        if(added) {
            System.out.println("Transaction successfully added.");
            repository.saveAccounts(service.getAccounts());
        }
        else {
            System.out.println("Account not found.");
        }
    }

    public static void viewAccountTransactions(FinanceService service, Scanner sc) {
        System.out.print("Please enter the account number: ");
        int accountNumber = sc.nextInt();
        sc.nextLine();

        ArrayList<Transaction> transactions = service.getAccountTransactions(accountNumber);

        if(transactions == null) {
            System.out.println("model.Account not found.");
            return;
        }

        System.out.println("Transactions");
        System.out.println("----------------");

        for(Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    public static void viewAccountSummary(FinanceService service, Scanner sc) {
        System.out.println("Please enter an account number: ");
        int accountNumber = sc.nextInt();
        sc.nextLine();

        service.printAccountSummary(accountNumber);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice = 0;
        FinanceFileRepository repository = new FinanceFileRepository("finance_data.txt");
        ArrayList<Account> loadedAccounts = repository.loadAccounts();
        FinanceService service = new FinanceService(loadedAccounts);

        while (choice != 5) {

            System.out.println("Menu: ");
            System.out.println("1. Create account");
            System.out.println("2. Add transaction");
            System.out.println("3. View account transactions");
            System.out.println("4. View account summary");
            System.out.println("5. Exit");

            choice = getValidMenuChoice(sc);

            switch (choice) {

                case 1:
                    createAccount(service, repository, sc);
                    break;

                case 2:
                    addTransaction(service, repository, sc);
                    break;

                case 3:
                    viewAccountTransactions(service, sc);
                    break;

                case 4:
                    viewAccountSummary(service, sc);
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid menu option.");
                    break;
            }
        }

        System.out.println("You have exited the menu.");

        sc.close();

    }
}