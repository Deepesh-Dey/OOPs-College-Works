//Program to ask the user to enter a roll number as only digits, course name and year of admission. Then display the roll no. as COURSE-NAME/ Roll No. / Year of admission.
import java.util.Scanner;
class Operation{
    public String makeRoll(String a, String b, int c){
        return(a+"/"+b+"/"+c%100);
    } 
}

public class Q21{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        String x,y;
        int n;
        System.out.println("Enter Course:(IMH, BTECH, IPH) ");
        x=sc.next();
        System.out.println("Enter roll no: ");
        y=sc.next();
        System.out.println("Enter year of addmission: ");
        n=sc.nextInt();
        System.out.println("your Roll number: " + obj.makeRoll(x,y,n));
    }
}