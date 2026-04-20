//Given any number, write a program using while loop to reverse the digits of the number.
import java.util.Scanner;

class Operation{
    int rev=0;
    public int reverse(int a){
        while(a>0){
            rev=rev*10+a%10;
            a/=10;
        }
        return (rev);
    } 
}

public class Q9{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        System.out.println("Enter Number: ");
        x=sc.nextInt();
        System.out.println("reverse of " + x + " is: " + obj.reverse(x));
    }
}