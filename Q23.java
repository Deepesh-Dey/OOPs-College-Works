//Write a Java Program to Delete All Repeated characters in a String. (GoodMorning becomes “Godmrni”)
import java.util.Scanner;

class Operation{
    public String delRepeated(String a){
        String str = "";
        for (int i=0; i<a.length(); i++){
            if (str.toLowerCase().indexOf(Character.toLowerCase(a.charAt(i))) == -1)
                str+=a.charAt(i);
        }
        return(str);

    }
}

public class Q23{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        String x;
        System.out.println("Enter String: ");
        x=sc.nextLine();
        System.out.println("new String: " + obj.delRepeated(x));
    }
}