// Question 9: Find the Largest Element in an Array

import java.util.Scanner;
import java.util.Arrays;

class LargestElementArray{

	
	public static void main(String args[]){
	
	Scanner sc = new Scanner(System.in);

	System.out.print("Enter 5 integers: ");
	
	int arr[] = new int[5];

	for(int i = 0 ; i < arr.length; i++){

		arr[i] = sc.nextInt();	
		
	}

	Arrays.sort(arr);

	int largest = arr[arr.length - 1];

	System.out.print("The largest element is: " + largest);

	}
}