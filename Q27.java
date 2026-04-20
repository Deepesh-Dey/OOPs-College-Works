//Design a Password Strength Tester which checks a password entered by the user, Count digits, symbols, uppercase letters and then display strength level.
import java.util.Scanner;

class Operation {
    public void checkStrength(String password) {
        int digits = 0, upper = 0, lower = 0, symbols = 0;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isDigit(ch))
                digits++;
            else if (Character.isUpperCase(ch))
                upper++;
            else if (Character.isLowerCase(ch))
                lower++;
            else
                symbols++;
        }

        // Display counts
        System.out.println("Digits: " + digits);
        System.out.println("Uppercase: " + upper);
        System.out.println("Lowercase: " + lower);
        System.out.println("Symbols: " + symbols);

        // Strength logic
        if (password.length() < 6) {
            System.out.println("Strength: Weak");
        }
        else if (digits > 0 && upper > 0 && lower > 0 && symbols > 0 && password.length() >= 8) {
            System.out.println("Strength: Strong");
        }
        else {
            System.out.println("Strength: Medium");
        }
    }
}

public class Q27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        System.out.print("Enter Password: ");
        String pwd = sc.nextLine();

        obj.checkStrength(pwd);
    }
}