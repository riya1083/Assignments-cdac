// Question 12: Sort an Array in Ascending order

import java.util.Scanner;
import java.util.Arrays;

class SortedArray{

	
	public static void main(String args[]){
	
	Scanner sc = new Scanner(System.in);

	System.out.print("Enter 5 integers: ");
	
	int arr[] = new int[5];

	for(int i = 0 ; i < arr.length; i++){

		arr[i] = sc.nextInt();	
		
	}

	Arrays.sort(arr);

	System.out.print("Sorted array: " + Arrays.toString(arr));

	}
}