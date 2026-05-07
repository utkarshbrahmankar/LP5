import java.rmi.*;

public class Server{
    public static void main(String[] args){
        try{
            TempConvImpl  server=new TempConvImpl();
            Naming.rebind("Server",server);
            System.out.println("Temperature Conversion Server started...");

        }
        catch(Exception e){
            System.out.println("Exception occured at Server"+ e.getMessage());
        }
    }
}