//Problem 2: Simple Age Checker (Using a Method)

import java.util.Scanner; 

class Age{

	void checkAgeCategory(int age){
	
		if(age < 18){
			
			System.out.print("you are a minor.");
		
		}else if(age > 59){
	
			System.out.print("you are a senior citizen.");
		
		}else{
		
			System.out.print("you are an adult.");

		}

	}
}

class AgeChecker{

	public static void main(String args[]){
	
	Scanner sc = new Scanner(System.in);
	
	System.out.print("Enter your age: ");
	int age = sc.nextInt();
	
	Age a = new Age();
	 a.checkAgeCategory(age);

	}
}