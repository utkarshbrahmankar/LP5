import java.rmi.*;
import java.rmi.server.*;

public class TempConvImpl extends UnicastRemoteObject implements TempConvIntf{
    public TempConvImpl() throws RemoteException {}

        public double convert(double c) throws RemoteException{
            return (c * 9 / 5) + 32;
        }
}