// Question 7: Find the Sum of All Elements in an Array

import java.util.Scanner;

class ArraySum{

	
	public static void main(String args[]){
	
	int sum = 0;
	Scanner sc = new Scanner(System.in);

	System.out.print("Enter 5 integers: ");
	
	int arr[] = new int[5];

	for(int i = 0 ; i < arr.length; i++){
	
		arr[i] = sc.nextInt();	
		sum = sum + arr[i];
	}

	for (int num : arr) {
		System.out.print("");
        	
        }

	 System.out.println("Sum of all elements: " + sum);
	}
}