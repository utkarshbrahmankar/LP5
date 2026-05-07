import java.rmi.*;

public interface Convertint extends Remote{
    double convert(double miles) throws RemoteException;
}