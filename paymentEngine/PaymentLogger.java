package paymentEngine;

import java.time.LocalDateTime;

public class PaymentLogger {

    public static void main(String[] args) {
        processPayment(-50.0);
    }

    public static void processPayment(double amount) {
        String status = "PENDING";

        try {
            System.out.println("Processing transaction...");
            if (amount <= 0) {
                throw new IllegalArgumentException("Invalid Amount: " + amount);
            }
            status = "SUCCESS: $" + amount;
        } catch (IllegalArgumentException e) {
            status = "FAILED: " + e.getMessage();
            System.out.println("Catching Error: ");

        } finally {
            System.out.println("[LOG SAVED]: " + LocalDateTime.now() + " | " + status);
            System.out.println("--- Connection Closed ---");

        }
    }
}