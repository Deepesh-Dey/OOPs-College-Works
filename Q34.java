//Reverse the elements in an array of integers without using a second array. 
import java.util.Scanner;

class Operation{
    public int[] arrRev(){
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length of the array: ");
        n=sc.nextInt();
        int[] arr = new int[n];
        for (int i=0; i<n; i++){
            System.out.println("Enter the value at index " + (i) + ": ");
            arr[i]=sc.nextInt();
        }
        for (int i=0; i<n/2; i++){
            int temp = arr[i];
            arr[i] = arr[n-i-1];
            arr[n-i-1]=temp;
        }
        return(arr);
    }
}


public class Q34{
    public static void main(String[] args){
        Operation obj = new Operation(); 
        int[] arr1=obj.arrRev(); 
        System.out.println("Reverse array: ");
        for (int e : arr1)
            System.out.print(e+" ");
    }
}