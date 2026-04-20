//Write a Java Program to Remove all Characters in Second String which are Present in First String.
import java.util.Scanner;

class Operation{
    public String delRepeated(String a, String b){
        String str = "";
        for (int i=0; i<b.length(); i++){
            if (a.indexOf(b.charAt(i)) == -1)
                str+=b.charAt(i);
        }
        return(str);

    }
}

public class Q24{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        String x,y;
        System.out.println("Enter First String: ");
        x=sc.nextLine();
        System.out.println("Enter Second String: ");
        y=sc.nextLine();
        System.out.println("new String: " + obj.delRepeated(x,y));
    }
}