//Write a program in java to take ‘n’ number of integer in an integer array. Create a 2D array where the first-row stores only the even array elements and the second row stores only the odd array elements. Keep in mind that the number of even and odd array elements may not be same (hence use jagged arrays).
import java.util.Scanner;
import java.util.ArrayList;

class Operation{
    public void to2D(int[] arr){
        ArrayList<Integer> even = new ArrayList<Integer>();
        ArrayList<Integer> odd = new ArrayList<Integer>();
        for (int i=0; i<arr.length; i++){
            if (arr[i]%2==0)
                even.add(arr[i]);       
            else
                odd.add(arr[i]);
        }
        int[][] arr1 = new int[2][];
        arr1[0]=new int[even.size()];
        arr1[1]=new int[odd.size()];
        for (int i=0; i<even.size(); i++){
            arr1[0][i]=even.get(i);
        }
        for (int i=0; i<odd.size(); i++){
            arr1[1][i]=odd.get(i);
        }

        for (int i=0; i<arr1.length; i++){
            for (int j=0; j<arr1[i].length; j++)
                System.out.print(arr1[i][j] + " ");
            System.out.println();
        }
    }  
}

public class Q37{
    public static void main(String[] args){
        Operation obj = new Operation();  
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter length of the array: ");
        int n=sc.nextInt();
        int[] arr = new int[n];
        for (int i=0; i<n; i++){
            System.out.println("Enter the value at index " + (i) + ": ");
            arr[i]=sc.nextInt();
        }
        obj.to2D(arr);
    }
}