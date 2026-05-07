import java.rmi.*;

public class Client {
    public static void main(String[] args) {

        try {
            if (args.length != 3) {
                System.out.println("Usage: java Client <server_ip> <string1> <string2>");
                return;
            }

            String url = "rmi://" + args[0] + "/StringServer";

            StringCompIntf obj = (StringCompIntf) Naming.lookup(url);

            String s1 = args[1];
            String s2 = args[2];

            String result = obj.compare(s1, s2);

            System.out.println("String 1: " + s1);
            System.out.println("String 2: " + s2);
            System.out.println("Lexicographically Larger String: " + result);

        } catch (Exception e) {
            System.out.println("Client error: " + e);
        }
    }
}