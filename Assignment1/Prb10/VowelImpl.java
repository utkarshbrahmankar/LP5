import java.rmi.*;
import java.rmi.server.*;

public class VowelImpl extends UnicastRemoteObject implements VowelIntf {

    public VowelImpl() throws RemoteException {}

    public int countVowels(String word) throws RemoteException {

        int count = 0;
        word = word.toLowerCase();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                count++;
            }
        }

        return count;
    }
}