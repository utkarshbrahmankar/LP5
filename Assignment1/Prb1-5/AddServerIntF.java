import java.rmi.*;

interface AddServerIntF extends Remote{
    double add(double num1,double num2) throws RemoteException;
    double subtract(double num1,double num2) throws RemoteException;
    double multiply(double num1,double num2) throws RemoteException;
    double divide(double num1,double num2) throws RemoteException;
    double powerOfTwo(int n) throws RemoteException;
}