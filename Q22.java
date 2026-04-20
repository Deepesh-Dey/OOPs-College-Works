//Write a Java Program to Search a Word Inside a String.
import java.util.Scanner;

class Operation{
    public boolean checkWord(String a, String b){
        if (a.contains(b))
            return(true);
        return(false);
    } 
}

public class Q22{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        String x,y;
        System.out.println("Enter String: ");
        x=sc.nextLine();
        System.out.println("Enter Word: ");
        y=sc.next();
        System.out.println("If (" + x + ") contains (" + y + "): " + obj.checkWord(x,y));
    }
}