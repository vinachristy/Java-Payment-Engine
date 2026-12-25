package paymentEngine;

import java.sql.SQLOutput;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptGenerator {

    public static void main(String[] args) {
        System.out.println(generateReceipt(120.75));

    }

    public static String generateReceipt(double amount) {
        String receipt = "";

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE | MMMM | dd");
        String date = LocalDateTime.now().format(formatter);

        try {
            System.out.println("--- Opening Receipt Printer ---");
            receipt += "DATE: " + date + "/n";

            if (Math.random() < 0.5 ) {
                throw new RuntimeException("Printer out of paper!");
            }

            receipt += "AMOUNT: $" + amount + "/n";
            receipt += "STATUS: SUCCESS";
            return receipt;

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
            return "RECEIPT ERROR: Please see cashier.";

        } finally {
            System.out.println("--- Closing Receipt Printer(CleanUp) ---");
        }



    }
}
