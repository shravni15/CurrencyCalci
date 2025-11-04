import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CurrencyConverterInterface extends Remote {
    double convert(double amount, String from, String to) throws RemoteException;
}
