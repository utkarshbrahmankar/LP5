import mpi.*;
import java.util.Random;

public class Average{
    public static void main(String[] args){
        MPI.Init(args);
        int rank=MPI.COMM_WORLD.Rank();
        int size=MPI.COMM_WORLD.Size();

        int n=8;
        int chunksize=n/size;
        int[] send=null;
        int[] recv=new int[chunksize];

        if(rank==0){
            send= new int[n];
            Random rand=new Random();
            for(int i=0;i<n;i++){
                send[i]=rand.nextInt(10)+1;
                System.out.print(send[i] + " ");
            }
            System.out.println(); // VERY IMPORTANT
        }
        else{
            send =new int[n];
        }

        MPI.COMM_WORLD.Scatter(
            send,0,chunksize,MPI.INT,
            recv,0,chunksize,MPI.INT,
            0
        );

        double localSum=0;
        for(int i=0;i<recv.length;i++){
            localSum+=recv[i];
        }
        double localAvg=localSum/chunksize;
        System.out.println("Process " + rank + " Local Avg: " + localAvg);

        double[] gathered=new double[size];
        MPI.COMM_WORLD.Gather(
            new double[]{localAvg} ,0,1,MPI.DOUBLE,
            gathered,0,1,MPI.DOUBLE,
            0
        );
        if(rank==0){
            double finalsum=0;
            for(int i=0;i<size;i++){
                finalsum += gathered[i];
            }
            double finalAvg = finalsum / size;
            System.out.println("Final Average: " + finalAvg);

        }
        MPI.Finalize();

    }
}