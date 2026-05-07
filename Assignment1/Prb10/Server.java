import java.rmi.*;

public class Server {
    public static void main(String[] args) {
        try {
            VowelImpl obj = new VowelImpl();

            Naming.rebind("VowelServer", obj);

            System.out.println("Vowel Counting Server started...");
        } catch (Exception e) {
            System.out.println("Server error: " + e);
        }
    }
}