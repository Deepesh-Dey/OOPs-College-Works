//Write a program to find the number of and sum of all integers less than 200 that are divisible by 7.
import java.util.Scanner;

class Operation{
    int sum=0,count=0;
    public void countMultipleOf7(int a){
        for(int i=1; i<a; i++){
            if (i%7==0){
                sum+=i;
                count++;
            }
        }
        return;
    } 
}

public class Q8{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        // System.out.println("Enter Number: ");
        // x=sc.nextInt();
        x=200;
        obj.countMultipleOf7(x);
        System.out.println("Total number of Multiples of 7 are " + obj.count + " and total sum of those multiples is: " + obj.sum);
    }
}