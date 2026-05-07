import java.rmi.*;

public class Server {
    public static void main(String[] args) {
        try {
            StringCompImpl obj = new StringCompImpl();

            Naming.rebind("StringServer", obj);

            System.out.println("String Comparison Server started...");
        } catch (Exception e) {
            System.out.println("Server error: " + e);
        }
    }
}