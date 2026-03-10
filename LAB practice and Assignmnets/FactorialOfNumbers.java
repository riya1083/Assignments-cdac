// Question 3: Calculate the Factorial of a number

import java.util.Scanner;

class FactorialOfNumbers{

	public static void main(String args[]){

	int calculate = 1;

	Scanner sc = new Scanner(System.in);
	int N;
	
	System.out.print("Enter a number: ");
	N = sc.nextInt();

	for(int i = 1 ; i<=N ; i++){
		calculate = calculate * i;
                
	}

		System.out.print("Factorial of"+ " "+ N + " "+ "is"+ " "+calculate);
	}
}