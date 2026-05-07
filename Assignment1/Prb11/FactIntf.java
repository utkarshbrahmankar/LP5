import java.rmi.*;

public interface FactIntf extends Remote {
    long factorial(int n) throws RemoteException;
}