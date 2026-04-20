// Create your own exception class and handle the scenario where a user needs to enter their age, but by mistake the user has provided a negative number in the input.
// Handle this situation by providing a suitable message.

import java.util.Scanner;

class WrongAge extends Exception{
    WrongAge(String str){
        super(str);
    }
}

public class Q51{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        try{
            if (age<0)
                throw new WrongAge("Age cant be negative ... !");
            else if (age<18)
                throw new WrongAge("Age is less than 18 ... Not Adult!");
            else
                System.out.println("Valid Age = "+age);
        }
        catch(WrongAge e){
            System.out.println(e.getMessage());
        }
    }
}