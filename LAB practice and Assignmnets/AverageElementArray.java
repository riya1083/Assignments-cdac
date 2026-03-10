// Question 10: Find the Average of Elements in an Array

import java.util.Scanner;
import java.util.Arrays;

class AverageElementArray{

	
	public static void main(String args[]){
	
	Scanner sc = new Scanner(System.in);

	System.out.print("Enter 5 integers: ");
	
	int arr[] = new int[5];

	for(int i = 0 ; i < arr.length; i++){

		arr[i] = sc.nextInt();	
		
	}

	double avg = Arrays.stream(arr).average().getAsDouble();


	System.out.print("The average of the numbers is: " + avg);

	}
}