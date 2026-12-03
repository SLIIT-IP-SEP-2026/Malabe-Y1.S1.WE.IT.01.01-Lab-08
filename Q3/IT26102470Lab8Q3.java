import java.util.Scanner;

public class IT26102470Lab8Q3{
	
	public static void main(String[] args){
		
		Scanner input = new Scanner(System.in);
		
		int[] numbers = new int[6];
		int max = 0;
		
		for (int i = 0; i < 6; i++){
			System.out.print("Enter a Positive Numbers ("+ (i+1) + " /6) : ");
			numbers[i] = input.nextInt();
			
			if (numbers[i] <= 0){
				System.out.println("ERROR : Please Enter ONLY Positive Numbers");
				i--;
			}
		}
			
		System.out.print("\nArray Contents :");
		
		max = numbers[0];
		for (int i = 0; i < 6; i++){
			System.out.print(numbers[i] + " ");
			if (numbers[i] > max){
				max = numbers[i];
			}
		}
		System.out.println("\nThe Maximum Number Entered: " + max);
	}
}