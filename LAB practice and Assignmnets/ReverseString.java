// Question 24: Reverse a String

import java.util.Scanner;
import java.io.*;

class ReverseString{

	public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter a String: ");

	String s = sc.nextLine();

	StringBuffer sbf = new StringBuffer(s);
	sbf.reverse();

	System.out.println("Reversed string: "+ sbf);
	}

}

