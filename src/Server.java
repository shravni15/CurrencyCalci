import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {

    public static void main(String[] args) {
        try {
            CurrencyConverterImpl converter = new CurrencyConverterImpl();

            // Create RMI registry on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // Bind the remote object in the registry
            registry.rebind("converter", converter);

            System.out.println("✅ Currency Converter RPC Server is running...");
        } catch (Exception e) {
            System.out.println("❌ Server Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
