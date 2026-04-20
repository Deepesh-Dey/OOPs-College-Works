//Write a function to print fibonacci series.
import java.util.Scanner;

class Operation{
    public int fibo(int a){
        if (a==1||a==2)
            return(a-1);
        return(fibo(a-1)+fibo(a-2));
    } 
}

public class Q5{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        System.out.println("Enter length: ");
        x=sc.nextInt();
        System.out.println("Fibonacci serien of length " + x + " is: ");
        for (int i=1; i <=x; i++)
            System.out.printf("%d ", obj.fibo(i));
    }
}