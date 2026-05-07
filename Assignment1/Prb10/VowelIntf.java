import java.rmi.*;

public interface VowelIntf extends Remote {
    int countVowels(String word) throws RemoteException;
}