import java.rmi.*;

public class Client{
    public static void main(String[] args){
        try{
            if (args.length != 2) {
                System.out.println("Usage: java Client <server_ip> <miles>");
                return;
            }

            String url = "rmi://" + args[0] + "/Server";
            Convertint obj = (Convertint) Naming.lookup(url);

            double miles=Double.parseDouble(args[1]);
            double km=obj.convert(miles);
            
            System.out.println("Miles: " + miles);
            System.out.println("Kilometers: " + km);

        }  
        catch(Exception e){
            System.out.println("Client error: " + e);
        }  
    }
}