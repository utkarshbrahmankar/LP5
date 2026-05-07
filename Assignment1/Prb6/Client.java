import java.rmi.*;

public class Client{
    public static void main(String[] args){
        try{
            if(args.length != 2){
                System.out.println("Usage: java Client <server_ip> <celsius>");
                return;
            }

            String url="rmi://"+args[0]+"/Server";
            TempConvIntf obj = (TempConvIntf) Naming.lookup(url);

            double c=Double.parseDouble(args[1]);
            double f= obj.convert(c);
            System.out.println("Celsius: " + c);
            System.out.println("Fahrenheit: " + f);
       }
        catch(Exception e){
            System.out.println("Exception occured at Server"+ e.getMessage());
        }
    }
}