/*Given a string, take the last char and return a new string with the last char added at the front and back, so "cat" yields "tcatt". The original string will be length 1 or more. 
backAround("cat") → "tcatt" 
backAround("Hello") → "oHelloo" 
backAround("a") → "aaa"
*/
import java.util.Scanner;

class Operation{
    public String backAround(String a){
        String rev = "";
        return (a.charAt(a.length()-1)+a.substring(0,a.length())+a.charAt(a.length()-1));
    }
}

public class Q18{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        String x;
        System.out.println("Enter String: ");
        x=sc.nextLine();
        System.out.println("result: " + obj.backAround(x));
    }
}