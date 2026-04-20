//Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered (No arrays to be used)

import java.util.Scanner;

class Operation{
    public void posOrNeg(){
        Scanner sc = new Scanner(System.in);
        String ch;
        int num;
        int p=0,n=0,z=0;
        do{
            System.out.println("Enter your number: ");
            num=sc.nextInt();
            if (num>0)
                p++;
            else if (num<0)
                n++;
            else
                z++;
            System.out.println("Do You want to enter Number: (y/n)");
            ch=sc.next();
        }while(ch.equals("y")||ch.equals("Y"));
        System.out.println("Total Number of positive Entered: "+p);
        System.out.println("Total Number of negative numbers Entered: "+n);
        System.out.println("Total Number of zeroes Entered : "+z);
        return ;
    } 
}

public class Q13{
    public static void main(String[] args){
        Operation obj = new Operation();
        obj.posOrNeg();
    }
}