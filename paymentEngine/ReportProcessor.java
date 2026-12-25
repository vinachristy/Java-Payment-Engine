package paymentEngine;

class BankTimeoutException extends Exception {}


public class ReportProcessor {
    public static void main(String[] args) {
        String[] reports = {"Monthly Taxes", "Weekly Payroll", "Daily Sales"};

        for (String report :reports) {
            try {
                sendReport(report);
            } catch (BankTimeoutException e) {
                System.out.println("ERROR: Bank timed out on " + report);
            }
        }
    }

    public static void sendReport(String name) throws BankTimeoutException {
        System.out.println("Attempting to send: " + name);

        if (name.equals("Weekly Payroll")) {
            throw new BankTimeoutException();
        }

        System.out.println("SUCCESS: " + name + " sent!");
    }
}
