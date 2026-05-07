import mpi.*;
import java.util.*;

public class Multiply{
    public static void main(String[] args){
        MPI.Init(args);
        int rank=MPI.COMM_WORLD.Rank();
        int size=MPI.COMM_WORLD.Size();
        int[] send=null;
        int n=8;
        int chunkSize = n / size;

        int[] recv=new int[chunkSize];

        if(rank==0){
            send = new int[]{1,2,3,4,5,6,7,8};            
        }
        else {
            send = new int[n]; // dummy array
        }
        MPI.COMM_WORLD.Scatter(
            send,0,chunkSize,MPI.INT,
            recv,0,chunkSize,MPI.INT,
            0
        );
        int prod=1;
        for(int i=0;i<recv.length;i++){
            prod *= recv[i];
        }
        System.out.println("Process "+rank+" Product "+prod);

        int[] gathered=new int[size];
        MPI.COMM_WORLD.Gather(
            new int[]{prod},0,1,MPI.INT,
            gathered,0,1,MPI.INT,
            0
        );

        if(rank==0){
            int finalprod=1;
            for(int i=0;i<size;i++){
                finalprod *= gathered[i];
            }
            System.out.println("Final Product: " +  finalprod);
        }
        MPI.Finalize();
    }
}