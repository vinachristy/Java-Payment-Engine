package paymentEngine;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

record PaymentRecord(String id, double amount, String currency) {}

public class ProtectedTransactionProcessor {
    public static void main(String[] args) {

        List<PaymentRecord> myTransactions = new ArrayList<>();
        Scanner reader = new Scanner(System.in);

        myTransactions.add(new PaymentRecord("txn-01", 10.50, "USD"));
        myTransactions.add(null);
        myTransactions.add(new PaymentRecord("txn-02", 500.0, "USD"));
        myTransactions.add(new PaymentRecord("txn-03", 10.25, "USD"));
        myTransactions.add(new PaymentRecord("txn-04", 10.25, "USD"));
        myTransactions.add(new PaymentRecord("txn-05", 15.25, "USD"));
        myTransactions.add(new PaymentRecord("txn-06", 20.26, "USD"));

        System.out.println("--- Payment Entry System ---");
        while (true) {
            System.out.print("Enter Amount (or type 'exit'): ");
            String input = reader.nextLine();

            if (input.equalsIgnoreCase("exit")) break;

            try {
                double amt = Double.parseDouble(input);
                myTransactions.add(new PaymentRecord("TXN-USER", amt, "USD"));
                System.out.println("✅ Added!");
            } catch (NumberFormatException e) {
                System.out.println("❌ Error: Invalid Number.");
            }
        }

        try {
            myTransactions.add(new PaymentRecord("txn-break", Double.parseDouble("Ten Dollars"), "USD"));
        } catch (NumberFormatException e) {
            System.out.println("\n⚠️ Skipping the broken test transaction.");
        }

        // Changed /n to \n for a clean new line!
        System.out.println("\n--- Final Report ---");

        List<String> finalReceipts = myTransactions.stream()
                .filter(Objects::nonNull)
                .filter(t -> t.amount() <= 100.0) // The "Bouncer"
                .map(t -> String.format("ID: %s | €%.2f", t.id().toUpperCase(), t.amount() * 0.92))
                .toList();

        finalReceipts.forEach(System.out::println);

        double totalEuros = myTransactions.stream()
                .filter(Objects::nonNull)
                .filter(t -> t.amount() <= 100.0) // Added this so the math matches the receipt!
                .mapToDouble(t -> t.amount() * 0.92)
                .sum();

        System.out.println("-------------------------");
        System.out.printf("Total of all valid items: €%.2f%n", totalEuros);
        System.out.println("App closed safely");
    }
}