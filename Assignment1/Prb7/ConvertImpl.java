import java.rmi.*;
import java.rmi.server.*;

public class ConvertImpl extends UnicastRemoteObject implements Convertint{
    public ConvertImpl() throws RemoteException {}

    public double convert(double miles) throws RemoteException{
        return miles * 1.60934;
    }
}