import java.rmi.*;
import java.rmi.server.*;

public class EchoImpl extends UnicastRemoteObject implements EchoIntf{
    public EchoImpl() throws RemoteException{}

    public String echo(String name) throws RemoteException{
        return "Hello"+name;
    }
}
