import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;

public class CurrencyConverterImpl extends UnicastRemoteObject implements CurrencyConverterInterface {

    private final HashMap<String, Double> rates;

    protected CurrencyConverterImpl() throws RemoteException {
        super();

        // Hardcoded currency exchange rates (base: USD)
        rates = new HashMap<>();
        rates.put("USD", 1.0);
        rates.put("EUR", 0.92);
        rates.put("INR", 83.0);
        rates.put("JPY", 151.0);
        rates.put("GBP", 0.78);
    }

    @Override
    public double convert(double amount, String from, String to) throws RemoteException {
        if (amount < 0) {
            throw new RemoteException("Amount cannot be negative.");
        }

        if (from == null || to == null || from.isEmpty() || to.isEmpty()) {
            throw new RemoteException("Currency fields cannot be empty.");
        }

        from = from.toUpperCase();
        to = to.toUpperCase();

        if (!rates.containsKey(from)) {
            throw new RemoteException("Invalid source currency: " + from);
        }

        if (!rates.containsKey(to)) {
            throw new RemoteException("Invalid target currency: " + to);
        }

        double inUSD = amount / rates.get(from);
        double converted = inUSD * rates.get(to);

        return Math.round(converted * 100.0) / 100.0;
    }
}
