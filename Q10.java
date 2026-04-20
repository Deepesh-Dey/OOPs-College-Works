//Write a program to determine the sum of the following series for a given value of n: 1 + 1/2 + 1/3 + ----- + 1/n. The value of n should be given interactively through the keyboard.
import java.util.Scanner;

class Operation{
    public float sumReci(int a){
        float sum=0.0f;
        for(int i=1; i<=a; i++){
            sum+=1.0/i;
        }
        return (sum);
    } 
}

public class Q10{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        System.out.println("Enter Number: ");
        x=sc.nextInt();
        System.out.println("Sum of the series (1 + 1/2 + 1/3 + ----- + 1/n) for n=" + x + " is: " + obj.sumReci(x));
    }
}