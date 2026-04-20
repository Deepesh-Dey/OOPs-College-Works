//Compress repeated characters. Example: "aaabbccc" → "a3b2c3"
import java.util.Scanner;

class Operation{
    public String com(String a){
        String str = "";
        int count=1;
        for (int i=0; i<a.length()-1; i++){
            if (a.charAt(i)==a.charAt(i+1)){
                count++;
            }
            else{
                str+=String.valueOf(a.charAt(i))+count;
                count=1;
            }
        }
        str+=String.valueOf(a.charAt(a.length()-1))+count;
        return(str);

    }
}

public class Q29{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        String x;
        System.out.println("Enter First String: ");
        x=sc.nextLine();
        System.out.println("compressed String: " + obj.com(x));
    }
}