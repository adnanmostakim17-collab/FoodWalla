package FoodWalla;

public class FoodWallet {

    String owner;
    double balance;

    // Constructor
    public FoodWallet(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    // Place Order
    public void placeOrder(double amount) {

        if (balance >= amount) {
            balance = balance - amount;
            System.out.println("Order Successful");
        } 
        else {
            System.out.println("Insufficient Balance");
        }
    }

    // Add Money
    public void addMoney(double amount) {
        balance = balance + amount;
        System.out.println("Money Added Successfully");
    }

    // Show Wallet Information
    public void showWalletInfo() {
        System.out.println("Owner: " + owner);
        System.out.println("Balance: " + balance);
    }
}
