// Write a program in java using variable length argument:
// a. To display the total number of argument.
// b. To Calculate the maximum of numbers in a given list of element.
// c. To get sum of all the element in the list
// d. Check if variable length argument can accept different type of argument or not.
import java.util.Scanner;

class Operation {

    // Varargs method
    public void analyze(int... nums) {

        // a. Total number of arguments
        System.out.println("Total arguments: " + nums.length);

        if (nums.length == 0) {
            System.out.println("No elements provided.");
            return;
        }

        // b. Maximum element
        int max = nums[0];

        // c. Sum of elements
        int sum = 0;

        for (int num : nums) {
            if (num > max)
                max = num;

            sum += num;
        }

        System.out.println("Maximum: " + max);
        System.out.println("Sum: " + sum);
    }

    // d. Different type check
    public void checkTypes(int... nums) {
        System.out.println("Varargs accepts only one type (here: int)");
    }
}

public class Q38 {
    public static void main(String[] args) {
        Operation obj = new Operation();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter value: ");
            arr[i] = sc.nextInt();
        }

        // Passing array to varargs
        obj.analyze(arr);

        obj.checkTypes(arr);
    }
}
