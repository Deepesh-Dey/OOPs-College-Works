//Given an int n, return the absolute difference between n and 21, if n is less than 21 otherwise return double the absolute difference. 
import java.util.Scanner;

class Operation{
    public int absDifference(int a){
        if (a<=21)
            return(21-a);
        return((a-21)*2);
    } 
}

public class Q2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        System.out.println("Enter Number 1: ");
        x=sc.nextInt();
        System.out.println("Result= "+obj.absDifference(x));
    }
}