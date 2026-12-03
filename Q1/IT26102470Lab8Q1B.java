import java.util.Scanner;

public class IT26102470Lab8Q1B{
	
	public  static void main(String[] args){
		
		Scanner input = new Scanner(System.in);
		
		int[] myArray = new int[5];
		int[] evenArray = new int[5];
		
		System.out.println("Enter 5 numbers :");
		
		for (int i = 0; i < 5; i++){
			System.out.print("Enter numbers" + (i + 1) + " : ");
			myArray[i] = input.nextInt();
		}
		System.out.println();
		System.out.println("myArray Contents : ");
		
		for (int i = 0; i <= 4; i++){
			System.out.print(myArray[i] + " ");
		}
		
		System.out.println();
		System.out.println();
		System.out.println("evenArray Contents : ");
		
		int j = 0;
		for (int i = 0; i < 5; i++){
			if (myArray[i]%2 == 0){
				evenArray[j] = myArray[i];
				j++;
			}
		}
		for (int i = 0; i <= 4; i++){
			System.out.print(evenArray[i] + " ");
		}
		
	}
	
}