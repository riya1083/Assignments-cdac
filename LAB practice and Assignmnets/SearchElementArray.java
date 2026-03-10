// Question 13: Check if an Array Contains a Specific Element

import java.util.Scanner;
import java.util.Arrays;
import java.util.List;

class SearchElementArray{

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        Integer arr[] = new Integer[5];   // Use Integer, not int

        System.out.print("Enter 5 integers: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the number to search: ");
        int key = sc.nextInt();

        // Convert array to List
        List<Integer> list = Arrays.asList(arr);

        if (list.contains(key)) {
            System.out.println("Found");
        } else {
            System.out.println("Not Found");
        }

    }
}
