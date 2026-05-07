import java.util.*; // Import Scanner and Arrays utility

public class Bully {

static boolean[] alive;   // Tracks whether process is UP (true) or DOWN (false)
static int n;             // Total number of processes
static int coordinator;   // Stores current coordinator (leader)
static int messages = 0;  // Counts total messages exchanged (for time complexity)

// Function to perform Bully Election
static void election(int p) {

    // Print which process initiated election
    System.out.println("\nProcess P" + (p + 1) + " starts election");

    boolean higherFound = false; // Flag to check if any higher process is alive

    // Loop through all higher-numbered processes
    for (int i = p + 1; i < n; i++) {

        if (alive[i]) { // If higher process is alive

            // Send ELECTION message
            System.out.println("P" + (p + 1) + " sends ELECTION to P" + (i + 1));
            messages++; // Count message

            // Higher process responds with OK
            System.out.println("P" + (i + 1) + " sends OK to P" + (p + 1));
            messages++; // Count message

            higherFound = true; // Higher process exists

            // Higher process takes over election
            election(i);

            return; // Stop current process
        }
    }

    // If no higher process found → current process becomes coordinator
    if (!higherFound) {

        coordinator = p; // Assign coordinator

        System.out.println("\n>>> Process P" + (p + 1) + " becomes COORDINATOR");

        // Send COORDINATOR message to all other active processes
        for (int i = 0; i < n; i++) {

            if (i != p && alive[i]) {

                System.out.println("P" + (p + 1) + " sends COORDINATOR to P" + (i + 1));
                messages++; // Count message
            }
        }
    }
}

// Function to display status of all processes
static void showStatus() {

    System.out.print("Status: ");

    for (int i = 0; i < n; i++) {
        System.out.print("P" + (i + 1) + (alive[i] ? "(UP) " : "(DOWN) "));
    }

    System.out.println();

    // Show current coordinator
    if (alive[coordinator]) {
        System.out.println("Current Coordinator = P" + (coordinator + 1));
    } else {
        System.out.println("No active coordinator");
    }
}

public static void main(String[] args) {

    Scanner sc = new Scanner(System.in); // Input object

    // Input number of processes
    System.out.print("Enter total number of processes: ");
    n = sc.nextInt();

    alive = new boolean[n]; // Initialize process array

    Arrays.fill(alive, true); // Initially all processes are UP

    coordinator = n - 1; // Highest process is initial coordinator

    int choice;

    // Menu-driven loop
    do {

        System.out.println("\n========= MENU =========");
        System.out.println("1. UP a process");
        System.out.println("2. DOWN a process");
        System.out.println("3. ELECT leader");
        System.out.println("4. SHOW STATUS");
        System.out.println("5. EXIT");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        switch (choice) {

            case 1:
                // Activate a process
                System.out.print("Process to UP (1-" + n + "): ");
                int up = sc.nextInt();
                alive[up - 1] = true;
                break;

            case 2:
                // Deactivate a process
                System.out.print("Process to DOWN (1-" + n + "): ");
                int down = sc.nextInt();
                alive[down - 1] = false;
                break;

            case 3:
                // Start election
                System.out.print("Start election from process (1-" + n + "): ");
                int p = sc.nextInt();

                if (!alive[p - 1]) {
                    System.out.println("Process is DOWN. Cannot start election.");
                } else {

                    messages = 0; // Reset message counter before election

                    election(p - 1); // Call election

                    // Print total messages exchanged
                    System.out.println("\nTotal messages exchanged = " + messages);

                    // Print time complexity explanation
                    System.out.println("Time Complexity (Bully Algorithm): O(n^2) in worst case");
                }
                break;

            case 4:
                showStatus();
                break;

            case 5:
                System.out.println("Exiting...");
                break;

            default:
                System.out.println("Invalid choice");
        }

    } while (choice != 5);
}

}
