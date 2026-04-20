// Write a Java program to consider an array that has been initialized by user input.
// Compute the division of each element with its adjacent index and use try and catch block to handle any exception that arises.
// Also try to access an index that is not part of the array and handle it using a suitable catch block.
import java.util.Scanner;
public class Q50{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element at position "+i+": ");
            arr[i] = sc.nextInt();
        }

        
            for (int i=0; i<n; i++){
                try{
                int num = arr[i]/arr[i+1];
                System.out.println("result #"+(i+1)+" = "+(float)arr[i]/arr[i+1]);
                }
                catch(ArithmeticException e){
                    System.out.println("Divided by Zero Exception... at position "+i);
                }
                catch(ArrayIndexOutOfBoundsException e){
                    System.out.println("Index Out Of Bound... at position "+i);
                }
                catch(Exception e){
                    System.out.println("Unexpcted Error");
                }
            }
        

    }
}