// Problem 4: User Input for Positive Numbers (Using do-while Loop)

import java.util.Scanner;

class Demo{

	void askForPositiveNumber(){

	Scanner sc = new Scanner(System.in);
	int number;
	
		do{
			System.out.print("Enter a positive number: ");
			number = sc.nextInt();
		}
		while(number <= 0);
		System.out.println("you entered a positive number: " + number);

	}
}

class PositiveNumber{

	public static void main(String args[]){

		Demo obj = new Demo();
		obj.askForPositiveNumber();
	}
}