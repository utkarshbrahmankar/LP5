import java.rmi.*;

public class Server{
    public static void main(String[] args){
        try{
            ConvertImpl obj=new ConvertImpl();
            Naming.rebind("Server",obj);
            System.out.println("Miles to Kilometer Server started...");
        }
        catch(Exception e){
            System.out.println("Server error: " + e);
        }
    }
}