//Write a Java program to create a new array list, add some elements (string) and print out the collection. Also write a function to swap two elements in an array list provided by the user.
import java.util.Scanner;
import java.util.ArrayList;
class Operation {

    // Function to swap elements
    public void swap(ArrayList<String> list, int i, int j) {
        if (i < 0 || j < 0 || i >= list.size() || j >= list.size()) {
            System.out.println("Invalid indices!");
            return;
        }

        String temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}

public class Q39 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Operation obj = new Operation();

        ArrayList<String> list = new ArrayList<>();

        // Taking input
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element: ");
            list.add(sc.nextLine());
        }

        // Print list
        System.out.println("Original List: " + list);

        // Swap input
        System.out.print("Enter first index to swap: ");
        int i = sc.nextInt();

        System.out.print("Enter second index to swap: ");
        int j = sc.nextInt();

        obj.swap(list, i, j);

        // Print updated list
        System.out.println("After Swapping: " + list);
    }
}