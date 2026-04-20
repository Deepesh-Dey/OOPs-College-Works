//Print the pyramid 
import java.util.Scanner;

class Operation{
    int sum=0,count=0;
    public void patt(int a){
        for(int i=1; i<=a; i++){
            System.out.print(" ".repeat(a-i));
            for (int j=i; j>0; j--){
                System.out.print(j);
            }
            for (int j=2; j<=i; j++){
                System.out.print(j);
            }
            System.out.println(" ".repeat(a-i));
        }

        for(int i=1; i<=a-1; i++){
            System.out.print(" ".repeat(i));
            for (int j=a-i; j>0; j--){
                System.out.print(j);
            }
            for (int j=2; j<=a-i; j++){
                System.out.print(j);
            }
            System.out.println(" ".repeat(a-i));
        }
        return;
    } 
}

public class Q30{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        System.out.println("Enter Number: ");
        x=sc.nextInt();
        obj.patt(x);
    }
}