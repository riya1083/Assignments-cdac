//Question 2: Print Multiples of 3 between 1 and N

import java.util.Scanner;

class MultipleOfNumbers{

	public static void main(String args[]){

	Scanner sc = new Scanner(System.in);
	int N;
	
	System.out.print("Enter a number: ");
	N = sc.nextInt();

	for(int i = 1 ; i<=N ; i++){
		if (i % 3 == 0) {
                System.out.print(i + " ");
            }
	}

	
	}
}