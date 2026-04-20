// Write a program to calculate factorial of a number (recursive)
import java.util.Scanner;

class Operation{
    public int recFac(int a){
        if (a==0)
            return(1);
        return(a*recFac(a-1));
    } 
}

public class Q4a{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        System.out.println("Enter Number: ");
        x=sc.nextInt();
        System.out.println("Factorial of " + x + " is: " + obj.recFac(x));
    }
}