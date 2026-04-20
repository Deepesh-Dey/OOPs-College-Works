//WAP to find duplicates elements in a 1d array and find their frequency of occurrence.
import java.util.Scanner;
import java.util.ArrayList;

class Operation{
    public void arrCount(){
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length of the array: ");
        n=sc.nextInt();
        int[] arr = new int[n];
        for (int i=0; i<n; i++){
            System.out.println("Enter the value at index " + (i) + ": ");
            arr[i]=sc.nextInt();
        }
        ArrayList<Integer> arrele = new ArrayList<Integer>();
        ArrayList<Integer> count = new ArrayList<Integer>();
        for (int i=0; i<n; i++){
            if (arrele.contains(arr[i])){
                count.set(arrele.indexOf(arr[i]),count.get(arrele.indexOf(arr[i])) + 1);
            }
            else{
                arrele.add(arr[i]);
                count.add(1);
            }
        }
        System.out.println("Duplicates only: ");
        for (int i=0 ; i<arrele.size(); i++){
            if (count.get(i)>1)
                System.out.printf("element %d : occurs %d times.\n",arrele.get(i), count.get(i));
        }
        return;
    }
}


public class Q35{
    public static void main(String[] args){
        Operation obj = new Operation(); 
        obj.arrCount(); 
    }
}