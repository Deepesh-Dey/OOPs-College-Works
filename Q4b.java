// Write a program to calculate factorial of a number (non recursive)
import java.util.Scanner;

class Operation{
    public int nonRecFac(int a){
        int fac=1;
        for (int i=1; i<=a; i++)
            fac*=i;
        return(fac);
    } 
}

public class Q4b{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        System.out.println("Enter Number: ");
        x=sc.nextInt();
        System.out.println("Factorial of " + x + " is: " + obj.nonRecFac(x));
    }
}