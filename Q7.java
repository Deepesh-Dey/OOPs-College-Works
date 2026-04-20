//Given a non-negative int n, return the count of the occurrences of 7 as a digit. 
import java.util.Scanner;

class Operation{
    int sum=0,count=0;
    public void count7(int a){
        while (a>0){
            if (a%10==7){
                sum+=7;
                count++;
            }
            a/=10;
        }
        return;
    } 
}

public class Q7{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        System.out.println("Enter Number: ");
        x=sc.nextInt();
        obj.count7(x);
        System.out.println("7 occurs " + obj.count + " times and total sum of those 7's is: " + obj.sum);
    }
}