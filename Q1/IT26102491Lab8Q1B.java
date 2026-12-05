import java.util.Scanner;
import java.util.Arrays;

	public class IT26102491Lab8Q1B{
			public static void main(String[] args){
       
			int myArray[] = new int[5];
        int evenArray[] = new int[5]; 
		
        int j = 1;
        int a = 0;
        int even;
		
        System.out.println("Enter 5 Numbers: ");
		
        Scanner input = new Scanner(System.in);
        
		for(int i = 0; i < 5; i++){
            
            System.out.print("Enter number " + j + ": ");
            myArray[i] = input.nextInt();
          
		  even = myArray[i] % 2;
            if(even == 0){
                evenArray[a] = myArray[i]; 
                a++;
            }
            j++;
        }
        System.out.println("myArray Contents: " + Arrays.toString(myArray) + " ");
        System.out.println("evenArray Contents: " + Arrays.toString(evenArray) + " ");
    }
}