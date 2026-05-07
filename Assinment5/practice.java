import java.util.*;

public class practice{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of nodes");
        int n=sc.nextInt();

        System.out.println("Ring is");
        for(int i=0;i<n;i++){
            System.out.print(i+"->");
        }
        System.out.println("0");

        int token=0;
        int choice;
        do{
            System.out.println("\nCurrent Token at Process: " + token);
            System.out.println("\nSender: "); int sender=sc.nextInt();
            System.out.println("\nReader: "); int reader=sc.nextInt();
            sc.nextLine();
            System.out.println("DATA TO SEND: "); String data=sc.nextLine();
            System.out.println("Token Passing");
            while(token!=sender){
                System.out.print(token + " -> ");
                token=(token+1)%n;
            }
            System.out.println(sender);
            System.out.println("\nProcess " + sender + " ENTERS Critical Section");
            System.out.println("Sending Data: " + data);
            
            int i=sender;
            while(i!=reader){
                System.out.println("Data forwarded By " + i + " To " + (i+1)%n);
                i = (i + 1) % n;
            }
            System.out.println("Receiver " + reader + " received data: " + data);
            System.out.println("Process " + sender + " EXITS Critical Section");

            token=(sender+1)%n;
            System.out.print("\nEnter 1 to continue, 0 to stop: ");
            choice = sc.nextInt();  
        }while(choice==1);
    }
}

