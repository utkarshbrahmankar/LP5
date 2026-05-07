import java.rmi.*;

import java.util.Scanner;

public class Client{
    public static void main(String[] args){
        try{

            if (args.length != 4) {
                System.out.println("Usage: java Client <server_ip> <num1> <num2> <n>");
                return;
            }

            String serverUrl="rmi://"+ args[0] +"/Server";
            AddServerIntF serverIntF= (AddServerIntF) Naming.lookup(serverUrl);

            double num1 = Double.parseDouble(args[1]);
            double num2 = Double.parseDouble(args[2]);
            int n = Integer.parseInt(args[3]);

    
            System.out.println("Number 1 is : " + num1);
            System.out.println("Number 2 is : "+ num2);

            System.out.println("-------------------------Results-------------------");
            System.out.println("Addition is " + serverIntF.add(num1,num2));
            System.out.println("Substraction is " + serverIntF.subtract(num1,num2));
            System.out.println("Multiplication is " + serverIntF.multiply(num1,num2));
            System.out.println("Division is " + serverIntF.divide(num1,num2));

            System.out.println("2^" + n + " = " + serverIntF.powerOfTwo(n));



        }
        catch(Exception e){
            System.out.println("Exception Occured at server"+ e.getMessage());
        }
    }
}