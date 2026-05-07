import mpi.*;   // Import MPI library for parallel communication

public class PracMPI {

    public static void main(String args[]) throws Exception {

        // Step 1: Initialize MPI environment
        MPI.Init(args);

        // Step 2: Get rank (ID of current process)
        int rank = MPI.COMM_WORLD.Rank();

        // Step 3: Get total number of processes
        int size = MPI.COMM_WORLD.Size();

        // Step 4: Declare array (only root will initialize)
        int[] send = null;

        // Total number of elements (must be divisible by number of processes)
        int n = 8;

        // Each process will get equal number of elements
        int chunkSize = n / size;

        // Step 5: Array to receive chunk for each process
        int[] recv = new int[chunkSize];

        // Step 6: Root process initializes the array
        if (rank == 0) {

            // Master creates the full array
            send = new int[]{1,2,3,4,5,6,7,8};

            // Display original array
            System.out.print("Original Array: ");
            for (int i : send)
                System.out.print(i + " ");
            System.out.println();

        } else {
            // Other processes create dummy array (not used but required)
            send = new int[n];
        }

        // Step 7: Scatter operation
        // Distributes parts of 'send' array to all processes into 'recv'
        MPI.COMM_WORLD.Scatter(
            send,          // source array (root)
            0,             // starting index
            chunkSize,     // elements per process
            MPI.INT,       // data type
            recv,          // destination array (each process)
            0,             // starting index in recv
            chunkSize,     // number of elements received
            MPI.INT,       // data type
            0              // root process
        );

        // Step 8: Each process computes local sum
        int localSum = 0;

        for (int i = 0; i < recv.length; i++) {
            localSum += recv[i];
        }

        // Step 9: Display intermediate result
        System.out.println("Process " + rank + " Local Sum: " + localSum);

        // Step 10: Create array to gather results (ALL processes must have it)
        int[] gathered = new int[size];

        // Step 11: Gather all local sums at root process
        MPI.COMM_WORLD.Gather(
            new int[]{localSum}, // sending local sum as array
            0,
            1,
            MPI.INT,
            gathered,            // root receives all sums
            0,
            1,
            MPI.INT,
            0                    // root process
        );

        // Step 12: Root computes final sum
        if (rank == 0) {

            int totalSum = 0;

            for (int i = 0; i < size; i++) {
                totalSum += gathered[i];
            }

            // Display final result
            System.out.println("Final Sum: " + totalSum);
        }

        // Step 13: Finalize MPI environment
        MPI.Finalize();
    }
}