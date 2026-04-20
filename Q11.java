//Write a Program to ask the user to enter the number of different values of coin a user has and calculate its net worth in Rs. 
import java.util.Scanner;

class Operation{
    public int wallet(){
        Scanner sc = new Scanner(System.in);
        int n,sum=0;
        System.out.println("Enter number of distict coins you have : ");
        n=sc.nextInt();
        for (int i=0; i<n; i++){
            int val=0,count=0;
            System.out.println("Enter the value of the coin number " + (i+1) + ": ");
            val=sc.nextInt();
            System.out.println("Enter the number of coins of type " + (i+1) + " you have: ");
            count=sc.nextInt();
            sum+=val*count;
            }
        return(sum);
    }  
}

public class Q11{
    public static void main(String[] args){
        Operation obj = new Operation();            
        System.out.println("Total amount in the wallet = " + obj.wallet() + " Rs.");
    }
}