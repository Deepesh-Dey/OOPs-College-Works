//Given 2 int, a and b, return true if one of them is 10 or if their sum is 10. 
import java.util.Scanner;

class Operation{
    public boolean check10(int a, int b){
        if (a==10||b==10||(a+b)==10)
            return(true);
        return(false);
    } 
}

public class Q3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x,y;
        System.out.println("Enter Number 1: ");
        x=sc.nextInt();
        System.out.println("Enter Number 1: ");
        y=sc.nextInt();
        System.out.println("Result= "+obj.check10(x,y));
    }
}