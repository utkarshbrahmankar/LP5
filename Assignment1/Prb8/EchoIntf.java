import java.rmi.*;

public interface EchoIntf extends Remote{
    public String echo(String name) throws RemoteException;
}