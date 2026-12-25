package paymentEngine;

public class BankSystem {

    public static void main(String[] args) {
        transferMoney(-2);
    }

    public static void transferMoney(int amount) {
        try {
            System.out.println("1. Connecting to Bank...");

            if (amount < 0) {
                throw new Exception("Negative money Error!");
            }
            System.out.println("2. Transferring $" + amount);
        } catch (Exception e) {
            System.out.println("3. Error: " + e.getMessage());
        }
        finally {
            System.out.println("4. Disconnecting from Bank safely.");
        }
        System.out.println("5. Transaction Attempt Finished.");
    }
}
