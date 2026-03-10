// Problem 5: Print Multiplication Table (Using for Loop)

import java.util.Scanner;

class Demo{

	void printMultiplicationTable(){
	
	Scanner sc = new Scanner(System.in);
	int num1;

	System.out.print("Enter a number: ");
	 num1 = sc.nextInt();

	for(int i = 1 ; i <= 10 ; i++){
	
		System.out.println((num1 + "x"+ i) + "="+ ( num1*i));
	}

	}
}

class Table{

	public static void main(String args[]){

		Demo obj = new Demo();
		obj.printMultiplicationTable();
	}
}