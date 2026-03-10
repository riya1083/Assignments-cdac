// Question 1: Print Numbers from 1 to N

import java.util.Scanner;

class Numbers{

	public static void main(String args[]){

	Scanner sc = new Scanner(System.in);
	int N;
	
	System.out.print("Enter a number: ");
	N = sc.nextInt();

	for(int i = 1 ; i <=N  ; i++){
	
		System.out.print(i + " ");
	}

	
	}
}