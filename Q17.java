/*Given a string, write a function that takes the string as a parameter and  returns a new string where the first and last chars have been exchanged. 
frontBack("code") → "eodc" 
frontBack("a") → "a" 
frontBack("ab") → "ba"
*/
import java.util.Scanner;

class Operation{
    public String frontBack(String a){
        String rev = "";
        if (a.length()==1)
            return(a);
        else{
            return (a.charAt(a.length()-1)+a.substring(1,a.length()-1)+a.charAt(0));
        }
    } 
}

public class Q17{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        String x;
        System.out.println("Enter String: ");
        x=sc.nextLine();
        System.out.println("result: " + obj.frontBack(x));
    }
}