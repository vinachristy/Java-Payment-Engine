package paymentEngine;

public class PaymentProcessor {
    public static void main(String[] args) {

        double[] payments = { 10.50, -5.00, 20.00, 0.00, 15.75};
        System.out.println("--- Starting Batch Process ---");

        for (double amount : payments) {
            try {
                processingSinglePayment(amount);
            } catch (IllegalArgumentException e) {
                System.out.println("Skipping Invalid Payment: " + e.getMessage());
            }
        }
        System.out.println("--- All valid payments processed! ---");
    }

    public static void processingSinglePayment(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive! (Got: " + amount + ")");
        }
        System.out.println("Successfully processed: $" + amount);
    }
}
