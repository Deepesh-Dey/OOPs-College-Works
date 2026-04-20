//Write a Java program to find the sum of even numbers in an integer array. 
import java.util.Scanner;

class Operation{
    int n,sum=0;
    public int arrSum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length of the array: ");
        n=sc.nextInt();
        int[] arr = new int[n];
        for (int i=0; i<n; i++){
            System.out.println("Enter the value at index " + (i+1) + ": ");
            arr[i]=sc.nextInt();
            if (arr[i]%2==0)
                sum+=arr[i];
            }
        return(sum);
    }  
}

public class Q32{
    public static void main(String[] args){
        Operation obj = new Operation();  
        int s=obj.arrSum();
        System.out.println("Sum = " + s );
    }
}
