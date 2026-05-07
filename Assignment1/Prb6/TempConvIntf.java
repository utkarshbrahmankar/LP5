import java.rmi.*;

public interface TempConvIntf extends Remote{
    double convert(double c) throws RemoteException;
}