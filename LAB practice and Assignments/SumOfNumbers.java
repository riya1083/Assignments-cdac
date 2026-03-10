// Problem 6: Calculate the Sum of Numbers from 1 to N (Using for Loop)

import java.util.Scanner;

class Demo{

	void  calculateSum(){
	
	int sum = 0;

	Scanner sc = new Scanner(System.in);
	int N;
	
	System.out.print("Enter a number: ");
	N = sc.nextInt();

	for(int i = 1 ; i <=N  ; i++){
	
		sum = sum + i;
	}

	System.out.println("The sum of numbers from 1 to"+ " "+ N + " "+ "is:" + " "+ sum);

	}
}

class SumOfNumbers{

	public static void main(String args[]){

		Demo obj = new Demo();
		obj.calculateSum();
	}
}