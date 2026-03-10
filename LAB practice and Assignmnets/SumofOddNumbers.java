// Question 5: Sum of Odd Numbers between 1 and N

import java.util.Scanner;

class SumOfOddNumbers{

	public static void main(String args[]){

	int calculate = 0;

	Scanner sc = new Scanner(System.in);
	int N;
	
	System.out.print("Enter a number: ");
	N = sc.nextInt();

	for(int i = 1 ; i<=N ; i++){
		if(i % 2 !=0){
			calculate = calculate + i;
		}
                
	}
		
		System.out.print("The sum of odd numbers from 1 to"+ " "+ N+ " "+ "is"+ " "+ calculate);
		
	}
}