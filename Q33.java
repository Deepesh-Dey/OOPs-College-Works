//Write a Java program to find the sum of diagonal elements in a 2D array. 
import java.util.Scanner;

class Operation{
    int sum=0;
    public int arrSumDia(){
        int r,c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows of the array: ");
        r=sc.nextInt();
        System.out.println("Enter number of columns of the array: ");
        c=sc.nextInt();
        int[][] arr = new int[r][c];
        for (int i=0; i<r; i++){
            for (int j=0; j<c; j++){
                System.out.println("Enter the value at index [" + (i) +"][" + (j) + "]: ");
                arr[i][j]=sc.nextInt();
            }
        }
        for (int i=0; i<Math.min(r,c); i++){
            sum+=arr[i][i];
        }
        return(sum);
    }  
}

public class Q33{
    public static void main(String[] args){
        Operation obj = new Operation();  
        int s=obj.arrSumDia();
        System.out.println("Sum of Diagonal elements= " + s );
    }
}