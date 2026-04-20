//Given a non-negative int n, return the sum of its digits  (non recursive)
import java.util.Scanner;

class Operation{
    public int nonRecSum(int a){
        int sum=0;
        while (a>0){
            sum+=a%10;
            a/=10;
        }
        return(sum);
    } 
}

public class Q6b{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        System.out.println("Enter Number: ");
        x=sc.nextInt();
        System.out.println("Factorial of " + x + " is: " + obj.nonRecSum(x));
    }
}