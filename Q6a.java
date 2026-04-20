//Given a non-negative int n, return the sum of its digits  (recursive)
import java.util.Scanner;

class Operation{
    public int recDigSum(int a){
        if (a==0)
            return(0);
        return(a%10 + recDigSum(a/10));
    } 
}

public class Q6a{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        System.out.println("Enter Number: ");
        x=sc.nextInt();
        System.out.println("Sum of digits of " + x + " is: " + obj.recDigSum(x));
    }
}