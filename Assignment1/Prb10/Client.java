import java.rmi.*;

public class Client {
    public static void main(String[] args) {

        try {
            if (args.length != 2) {
                System.out.println("Usage: java Client <server_ip> <word>");
                return;
            }

            String url = "rmi://" + args[0] + "/VowelServer";

            VowelIntf obj = (VowelIntf) Naming.lookup(url);

            String word = args[1];

            int count = obj.countVowels(word);

            System.out.println("Word: " + word);
            System.out.println("Number of Vowels: " + count);

        } catch (Exception e) {
            System.out.println("Client error: " + e);
        }
    }
}