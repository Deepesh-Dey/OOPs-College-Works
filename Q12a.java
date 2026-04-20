//Write a program to ask the user to enter a number and print the number as Roman  Numeral.
import java.util.Scanner;

class Operation{
    public String intToRoman(int a){
        String[] symbol = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        int[] value = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String roman ="";
        for (int i=0; i<value.length; i++){
            while (a>=value[i]){
                roman+=symbol[i];
                a-=value[i];
            }
        }
        return (roman);
    } 
}

public class Q12a{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        int x;
        System.out.println("Enter Number: (between 1 and 3999) ");
        x=sc.nextInt();
        System.out.println("Roman Number for " + x + " is: " + obj.intToRoman(x));
    }
}
