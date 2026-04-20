//Create an array of size ‘n’ and total elements present in the array is denoted by ‘totalElement’. Both the values are entered by user. To perform deletion a variable ‘loc’ is entered by user that denotes the index position where the deletion must take place. After deletion the remaining elements should be shifted. Write a java program to perform the above mentioned operation.
import java.util.Scanner;

class Operation{
    public void delLoc(int[] arr, int loc,int totalElements){
        for (int i=loc; i<totalElements; i++){
            arr[i]=arr[i+1];
        }
        return;
    }  
}

public class Q36{
    public static void main(String[] args){
        Operation obj = new Operation();  
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter length of the array: ");
        int n=sc.nextInt();
        System.out.println("Enter total elements of the array: ");
        int totalElements=sc.nextInt();
        int[] arr = new int[n];
        for (int i=0; i<totalElements; i++){
            System.out.println("Enter the value at index " + (i+1) + ": ");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the position to be deleted: ");
        int loc=sc.nextInt();
        obj.delLoc(arr,loc,totalElements);
        totalElements--;
        System.out.println("New array; ");
        for (int e: arr){
            System.out.print(e+ " ");
        }
    }
}