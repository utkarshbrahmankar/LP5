import java.rmi.*;

public class Client {
    public static void main(String[] args) {

        try {
            if (args.length != 2) {
                System.out.println("Usage: java Client <server_ip> <number>");
                return;
            }

            String url = "rmi://" + args[0] + "/FactServer";

            FactIntf obj = (FactIntf) Naming.lookup(url);

            int n = Integer.parseInt(args[1]);

            long result = obj.factorial(n);

            System.out.println("Number: " + n);
            System.out.println("Factorial: " + result);

        } catch (Exception e) {
            System.out.println("Client error: " + e);
        }
    }
}