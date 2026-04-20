//Program to ask the user to input a roll number and verify its format as BTECH/-----/-- (- represents a number).
import java.util.Scanner;
class Operation{
    public boolean checkRoll(String a){
        String[] rev = a.split("/");
        if (rev.length==3 && rev[0].equals("BTECH") && rev[1].length()==5  && rev[2].length()==2){
            try{
                Integer.parseInt(rev[1]); 
                Integer.parseInt(rev[2]);
                return(true);
            }
            catch(Exception e){
                System.out.println("Not Integer...");
                return (false);
            }
        }
        else{
            return (false);
        }
    } 
}

public class Q20{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        String x;
        System.out.println("Enter Roll no: ");
        x=sc.next();
        System.out.println("result: " + obj.checkRoll(x));
    }
}