import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            CurrencyConverterInterface converter =
                    (CurrencyConverterInterface) registry.lookup("converter");

            Scanner sc = new Scanner(System.in);

            System.out.println("=== RPC Currency Converter (Java RMI) ===");

            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();

            sc.nextLine(); // Clear buffer

            if (amount < 0) {
                System.out.println("❌ Amount cannot be negative.");
                return;
            }

            System.out.print("From currency (USD/EUR/INR/JPY/GBP): ");
            String from = sc.nextLine().trim().toUpperCase();

            if (!from.matches("[A-Za-z]+")) {
                System.out.println("❌ Invalid currency format.");
                return;
            }

            System.out.print("To currency (USD/EUR/INR/JPY/GBP): ");
            String to = sc.nextLine().trim().toUpperCase();

            if (!to.matches("[A-Za-z]+")) {
                System.out.println("❌ Invalid currency format.");
                return;
            }

            try {
                double result = converter.convert(amount, from, to);
                System.out.println("\n✅ Converted Amount: " + result + " " + to);
            } catch (Exception e) {
                System.out.println("\n❌ Conversion Error: " + e.getMessage());
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("\n❌ Client Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
