import java.rmi.*;
import java.rmi.server.*;

public class ServerImpl extends UnicastRemoteObject implements AddServerIntF{
    public ServerImpl() throws RemoteException{
    }

    public double add(double num1,double num2) throws RemoteException{
        return num1+num2;
    }
    public double subtract(double num1,double num2) throws RemoteException{
        return num1-num2;
    }
    public double multiply(double num1,double num2) throws RemoteException{
        return num1*num2;
    }
    public double divide(double num1,double num2) throws RemoteException{
        if(num2 != 0){
            return num1/num2;
        }
        else{
            System.out.println("Cannot divide number by zero");
        }
        return num1/num2;
    }

    public double powerOfTwo(int n) throws RemoteException {
        //return Math.pow(2, n);

        double result = 1;

        for (int i = 0; i < n; i++) {
            result = result * 2;
        }

        return result;
    }

}