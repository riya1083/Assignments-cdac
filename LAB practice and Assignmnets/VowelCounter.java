// Question 25: Count Vowels in a String

import java.util.Scanner;

class VowelCounter{
    
	public static void main(String[] args) {
        
        int count = 0;
	
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter a String: ");
        
	String str= sc.nextLine(); 
        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        System.out.println("The number of vowels in " + str+ " "+ "is: " + count);
    }
}
