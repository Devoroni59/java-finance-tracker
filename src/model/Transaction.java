package model;

public class Transaction {

    private String description;
    private double amount;
    private String date;
    private String type;

    public Transaction(String description, double amount, String date, String type) {

        this.description = description;
        this.amount = amount;
        this.date = date;
        this.type = type;

    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Date: " + date +
                "\nType: " + type +
                "\nAmount: $" + amount +
                "\nDescription: " + description;
    }

}
