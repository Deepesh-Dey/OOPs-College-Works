// Create a user-defined exception named CheckArgumentException to check the number of arguments an array passed to a function contains.
// If the number of arguments is less than 5, throw the CheckArgumentException.
// Else, print the addition (sum) of all the five numbers of the array.
import java.util.Scanner;
class CheckArgumentException extends Exception{
    CheckArgumentException(String str){
        super(str);
    }
}

class Q52{

    public static void check(int ... nums) throws CheckArgumentException{
        if (nums.length<5)
            throw new CheckArgumentException("Less tahn 5 args");
        int sum=0;
        for (int e: nums)
            sum+=e;
        System.out.println("Sum of all the elements = "+sum);
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element at position "+i+": ");
            arr[i] = sc.nextInt();
        }
        try{
            check(arr);
        }
        catch (CheckArgumentException e){
            System.out.println(e.getMessage());
        }
        

    }
}