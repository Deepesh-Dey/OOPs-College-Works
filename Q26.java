//Reverse the string but not the words. Eg. I/P: Birla institute of technology O/P: technology of institute Birla.
import java.util.Scanner;

class Operation{
    public String rev(String a){
        String str = "";
        String[] arr=a.split(" ");
        for (int i=0; i<arr.length; i++){
                str+=arr[arr.length-i-1]+" ";
        }
        return(str);

    }
}

public class Q26{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        String x;
        System.out.println("Enter First String: ");
        x=sc.nextLine();
        System.out.println("Reverse String: " + obj.rev(x));
    }
}