// Question 28: String Creation with new Keyword

class StringNew{

	public static void main(String args[]){
	
	String str1 = new String("hello");
	String str2 = new String("hello");

	System.out.println("Both variables point to the same object: "+ (str1.equals(str2))); 

	}
}