import java.rmi.*;
public class Client{
    public static void main(String[] args){
        try{

            String url="rmi://"+ args[0]+ "/EchoServer";
            EchoIntf obj =(EchoIntf) Naming.lookup(url);


            String name=args[1];
            System.out.println("Server Response is" + obj.echo(name));
        }
        catch(Exception e){
            System.out.println("Client error"+ e.getMessage());
        }
    }
}