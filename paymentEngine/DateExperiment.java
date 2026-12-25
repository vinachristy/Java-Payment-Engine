package paymentEngine;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateExperiment {
    public static void main(String[] args) {

        LocalDate today = LocalDate.now();

        DateTimeFormatter stylist = DateTimeFormatter.ofPattern("EEEE/yyyy/MMMM/dd");
        System.out.println("The 'Pretty' Date is: " + today.format(stylist));


        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter receiptStyle = DateTimeFormatter.ofPattern("EEEE, MMM dd | HH:mm");
        System.out.println("Receipt Time: " + now.format(receiptStyle));
    }
}
