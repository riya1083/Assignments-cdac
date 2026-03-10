// Question 4: Print Even Numbers from 1 to N

import java.util.Scanner;

class EvenNumbers{

	public static void main(String args[]){

	int calculate = 1;

	Scanner sc = new Scanner(System.in);
	int N;
	
	System.out.print("Enter a number: ");
	N = sc.nextInt();

	for(int i = 1 ; i<=N ; i++){
		if(i % 2 ==0){
			System.out.print(i+ " ");
		}

	}
                
	}
}