package paymentEngine;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class SettingsLoader {

    public static void main(String[] args) {
        loadBankSettings();
    }

    public static void loadBankSettings() {
        FileReader reader = null;
        try {
            System.out.println("1. Searching for 'config.txt'...");

            reader = new FileReader("config.txt");

            System.out.println("2. File found! Reading settings...");

        } catch (FileNotFoundException e) {
            System.out.println("3. ERROR: The settings file is missing!.");
        } finally {
            System.out.println("4. Cleaning up file resources...");
        }
        System.out.println("5. Loader finished.");
    }
}
