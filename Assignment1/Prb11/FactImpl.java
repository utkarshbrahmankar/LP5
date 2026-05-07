import java.rmi.*;
import java.rmi.server.*;

public class FactImpl extends UnicastRemoteObject implements FactIntf {

    public FactImpl() throws RemoteException {}

    public long factorial(int n) throws RemoteException {

        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        return fact;
    }
}