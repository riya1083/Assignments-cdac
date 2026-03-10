//Problem 1: Sum of Two Numbers (Using a Method)

import java.util.Scanner; 

class Add{

	int sumOfTwoNumbers(int FirstNumber , int SecondNumber){
	
		int result = FirstNumber + SecondNumber ;

		return result;

	}
}

class Addition{

	public static void main(String args[]){
	
	Scanner sc = new Scanner(System.in);
	
	System.out.print("Enter 1st number: ");
	int FirstNumber = sc.nextInt();
	
	System.out.print("Enter 2nd number: ");
	int SecondNumber = sc.nextInt();


	Add s = new Add();
	int sum = s.sumOfTwoNumbers(FirstNumber , SecondNumber);


	System.out.println("the sum of"+ " "+ FirstNumber + " "+ " and"+ " "+ SecondNumber + " "+ "is"+ " "+ sum);
	}
}