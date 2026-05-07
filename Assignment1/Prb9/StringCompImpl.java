import java.rmi.*;
import java.rmi.server.*;

public class StringCompImpl extends UnicastRemoteObject implements StringCompIntf {

    public StringCompImpl() throws RemoteException {}

    public String compare(String s1, String s2) throws RemoteException {

        if (s1.compareTo(s2) > 0) {
            return s1;
        } else {
            return s2;
        }
    }
}