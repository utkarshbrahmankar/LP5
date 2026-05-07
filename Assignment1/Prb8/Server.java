import java.rmi.*;

public class Server{
    public static void main(String[] args){
        try{
            EchoImpl obj =new EchoImpl();
            Naming.rebind("EchoServer",obj);
            System.out.println("server start");
        }
        catch(Exception e){
            System.out.println("Server error"+ e.getMessage());
        }
    }
}