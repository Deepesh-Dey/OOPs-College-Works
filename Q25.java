//Write a Java Program to Validate an Email Address Format.
import java.util.Scanner;

class Operation {
    public boolean checkEmail(String a) {
        if (a.contains("@") && a.contains(".")) {

            String[] str1 = a.split("@");

            if (str1.length == 2) {
                String local = str1[0];
                String domain = str1[1];

                String[] str2 = domain.split("\\.");

                if (str2.length == 2) {
                    if (local.length() > 0 && str2[0].length() > 0 && str2[1].length() > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

public class Q25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        System.out.println("Enter Email: ");
        String x = sc.nextLine();

        System.out.println("Valid: " + obj.checkEmail(x));
    }
}