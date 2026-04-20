//Given two int values, return their sum if the two values are the same otherwise return double their sum.
import java.util.Scanner;

class Operation{
    public int sumOrDouble(int a, int b){
        if (a==b)
            return(a+b);
        return(2*(a+b));
    } 
}

public class Q1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x,y;
        System.out.println("Enter Number 1: ");
        x=sc.nextInt();
        System.out.println("Enter Number 2: ");
        y=sc.nextInt();
        System.out.println("Result= "+obj.sumOrDouble(x,y));
        sc.close();
    }
}