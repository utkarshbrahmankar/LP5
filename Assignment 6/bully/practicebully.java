import java.util.*;

public class practicebully{
        static boolean[] alive;
        static int n;
        static int message=0;
        static int coordinator;

        static void election(int p){
            System.out.println("Process p" + p +"starts election");
            boolean higherAlive=false;
            for(int i=p+1;i<n;i++){
                if(alive[i]){
                    higherAlive=true;
                    System.out.println("Election " + p + " to " + i);
                    message++;
                    System.out.println("OK " + i +" -> "+p);
                    message++;
                    election(i);
                    return;
                }
            }

            if(!higherAlive){
                coordinator=p;
                System.out.println("\n>>> Process " + p + " becomes COORDINATOR");
                for(int i=0;i<n;i++){
                    if(i!=p && alive[i]){
                        System.out.println("COORDINATOR: " + p + " -> " + i);
                        message++;
                    }
                }
            }
            
        }

    static void status(){
        System.out.print("Status: ");
        for (int i = 0; i < n; i++) {
            System.out.print(i + (alive[i] ? "(UP) " : "(DOWN) "));
        }
        System.out.println();
        if (alive[coordinator]) {
        System.out.println("Current Coordinator = P" + (coordinator));
        } else {
            System.out.println("No active coordinator");
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter total number of processes: ");
        n=sc.nextInt();
        alive=new boolean[n];
        Arrays.fill(alive,true);
        coordinator=n-1;
        int choice;

        do{
            System.out.println("\n=========Menu=======\n");
            System.out.println("1. UP a process");
            System.out.println("2. DOWN a process");
            System.out.println("3. ELECT leader");
            System.out.println("4. SHOW STATUS");
            System.out.println("5. EXIT");


            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.print("Process to UP: ");
                    alive[sc.nextInt()] = true;
                    break;

                case 2:
                    System.out.print("Process to down: ");
                    alive[sc.nextInt()] = false;
                    break;

                case 3:
                    System.out.print("Start election from process: ");
                    int p = sc.nextInt();
                    if(!alive[p]){
                        System.out.println("Process is DOWN");
                        break;
                    }
                    message=0;
                    election(p);
                    System.out.println("\nTotal messages exchanged = " + message);
                    System.out.println("Time Complexity (Worst Case) = O(n^2)");

                    break;
                case 4:
                    status();
                    break;                            
                
                case 5:
                    System.out.println("Exiting...");
                    break;

                    
            }


        }while(choice!=5);
    }
}