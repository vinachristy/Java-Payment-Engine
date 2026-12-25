package paymentEngine;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Payment {
    public static void main(String[] args) {
        DateTimeFormatter stylist = DateTimeFormatter.ofPattern("EEEE | MMMM | dd");

        LocalDate today = LocalDate.now();

        LocalDate dueDate = today.plusDays(10);
        System.out.println("Payment is due on: " + dueDate.format(stylist));

    }
}
