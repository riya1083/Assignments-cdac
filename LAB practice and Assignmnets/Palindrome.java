// Question 26: Check if a String is a palindrome

import java.util.Scanner;
import java.io.*;

class Palindrome{

	public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter a String: ");

	String s = sc.nextLine();

	StringBuffer sbf = new StringBuffer(s);
	sbf.reverse();

	if(sbf == sbf.reverse()){
		System.out.print("The string "+ sbf+ " "+ "is a palindrome.");


	}
	}

}

