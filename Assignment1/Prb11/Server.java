import java.rmi.*;

public class Server {
    public static void main(String[] args) {
        try {
            FactImpl obj = new FactImpl();

            Naming.rebind("FactServer", obj);

            System.out.println("Factorial Server started...");
        } catch (Exception e) {
            System.out.println("Server error: " + e);
        }
    }
}