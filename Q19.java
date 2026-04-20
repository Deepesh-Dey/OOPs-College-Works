//Given a string, return true if the string starts with "hi" and false otherwise.
import java.util.Scanner;

class Operation{
    public boolean checkHi(String a){
        String rev = "";
        if (a.contains("hi"))
            return(true);
        return(false);
    } 
}

public class Q19{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        String x;
        System.out.println("Enter String: ");
        x=sc.nextLine();
        System.out.println("contains \"hi\": " + obj.checkHi(x));
    }
}