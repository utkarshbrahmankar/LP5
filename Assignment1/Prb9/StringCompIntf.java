import java.rmi.*;

public interface StringCompIntf extends Remote {
    String compare(String s1, String s2) throws RemoteException;
}