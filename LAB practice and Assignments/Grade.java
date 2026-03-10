// Problem 1: Grade Evaluation System
class Average{
	
	int Maths = 80;
	int Science = 85;
	int History = 90;
	

	int calculateAverage(){
		
		int average = (Maths + Science + History)/3;
	
		return average;
	}
}



class Grade{
	
	public static void main(String args[]){

	Average A1 = new Average();
	int avgMarks = A1.calculateAverage();

	System.out.println("Average Marks: " + avgMarks);

	if(avgMarks >= 90){
		
		System.out.println("Grade: A");
	
	}else if(avgMarks >= 70){
		
			System.out.println("Grade: B");
	
	}else if(avgMarks >= 50){
		
			System.out.println("Grade: C");

	}else if(avgMarks >= 30){
		
			System.out.println("Grade: D");
	
	}else{
		System.out.println("Fail");
	}
	
	}
}







