//Patterns 
import java.util.Scanner;

class Operation{
    int sum=0,count=0;
    public void patt(int a){
        for(int i=1; i<=a; i++){
            System.out.println("* ".repeat(i));
        }

        for(int i=1; i<=a; i++){
            System.out.println("  ".repeat(i) + "* ".repeat(a-i));
        }
        return;
    } 
}

public class Q16{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        System.out.println("Enter Number: ");
        x=sc.nextInt();
        obj.patt(x);
    }
}