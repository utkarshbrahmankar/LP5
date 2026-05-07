import mpi.*;

public class Reciprocal {
    public static void main(String[] args) {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int n = size;  // as per problem statement

        int[] send = new int[n];
        int[] recv = new int[1];

        // ROOT PROCESS initializes array
        if (rank == 0) {
            System.out.print("Original Array: ");
            for (int i = 0; i < n; i++) {
                send[i] = i + 1;
                System.out.print(send[i] + " ");
            }
            System.out.println();
        }

        // SCATTER (1 element per process)
        MPI.COMM_WORLD.Scatter(
                send, 0, 1, MPI.INT,
                recv, 0, 1, MPI.INT,
                0
        );

        // COMPUTE RECIPROCAL
        double localReciprocal = 1.0 / recv[0];

        System.out.println("Process " + rank +
                " received " + recv[0] +
                " -> reciprocal: " + localReciprocal);

        // GATHER RESULTS
        double[] gathered = new double[n];

        MPI.COMM_WORLD.Gather(
                new double[]{localReciprocal}, 0, 1, MPI.DOUBLE,
                gathered, 0, 1, MPI.DOUBLE,
                0
        );

        // ROOT PROCESS PRINTS FINAL ARRAY
        if (rank == 0) {
            System.out.print("Reciprocal Array: ");
            for (int i = 0; i < n; i++) {
                System.out.print(gathered[i] + " ");
            }
            System.out.println();
        }

        MPI.Finalize();
    }
}