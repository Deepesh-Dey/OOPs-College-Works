//Write a program to enter the numbers till the user wants and at the end the program should display the largest and smallest numbers entered
import java.util.Scanner;

class Operation{
    public void maxMin(){
        Scanner sc = new Scanner(System.in);
        String ch;
        int num;
        int max=-9999,min=9999;
        do{
            System.out.println("Enter your number: ");
            num=sc.nextInt();
            if (num>max)
                max=num;
            if (num<min)
                min=num;
            System.out.println("Do You want to enter Number: (y/n)");
            ch=sc.next();
        }while(ch.equals("y")||ch.equals("Y"));
        System.out.println("Maximum Number Entered: "+max);
        System.out.println("Minimum Number Entered: "+min);
        return ;
    } 
}

public class Q14{
    public static void main(String[] args){
        Operation obj = new Operation();
        obj.maxMin();
    }
}