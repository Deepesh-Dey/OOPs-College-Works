//Check whether two strings are anagrams.
import java.util.Scanner;

class Operation{
    public boolean chcekAnagrams(String a, String b){
        String str = "";
        for (int i=0; i<b.length(); i++){
            if (a.indexOf(b.charAt(i)) == -1)
                str+=b.charAt(i);
        }
        return(str=="");

    }
}

public class Q28{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        String x,y;
        System.out.println("Enter First String: ");
        x=sc.next();
        System.out.println("Enter Second String: ");
        y=sc.next();
        System.out.println("Anagrams: " + obj.chcekAnagrams(x,y));
    }
}