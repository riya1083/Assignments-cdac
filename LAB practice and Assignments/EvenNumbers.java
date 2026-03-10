// Problem 3: Print Even Numbers (Using while Loop)

class Demo{
		
		void printEvenNumbers(){
		
			int i = 1;
			while(i <= 50){
				if(i % 2 == 0){
				System.out.print(i + " ");
				}
			i++;
			}

		}
	}

class EvenNumbers{

	public static void main(String args[]){
	
		Demo obj = new Demo();
		obj.printEvenNumbers();
	}
}