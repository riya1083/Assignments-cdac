// Question 11: Count Positive and Negative Numbers in an Array

import java.util.Scanner;

class CountPositiveNegativeArray{

	
	public static void main(String args[]){
	
	int positive = 0;
	int negative = 0;
	Scanner sc = new Scanner(System.in);

	System.out.print("Enter 6 integers: ");
	
	int arr[] = new int[6];

	for(int i = 0 ; i < arr.length; i++){

		arr[i] = sc.nextInt();	
		
	}


	 for (int num : arr) {
            if (num > 0) {
                positive++;
            } else if (num < 0) {
                negative++;
            }
        }

        System.out.println("Positive numbers: " + positive);
        System.out.println("Negative numbers: " + negative);

	}
}