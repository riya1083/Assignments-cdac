// Question 8: Print All Names in a String Array

import java.util.Scanner;

class StringArray{

	
	public static void main(String args[]){
	
	Scanner sc = new Scanner(System.in);

	System.out.print("Enter 4 names: ");
	
	String arr[] = new String[4];

	for(int i = 0 ; i < arr.length; i++){

		arr[i] = sc.next();	
		
	}

	for (String name : arr) {
		System.out.println(name);
        	
        }

	}
}