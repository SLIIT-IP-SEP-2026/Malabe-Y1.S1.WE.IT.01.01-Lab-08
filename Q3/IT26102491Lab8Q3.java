import java.util.Arrays;
import java.util.Scanner;

	public class IT26102491Lab8Q3{
		public static void main(String[] args){
        
        int num[] = new int[6];
         int number;
        
        int j = 0;
    
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < 6; i++){
      
            System.out.print("Enter a Positive Number (" + (i + 1) + "/6): ");
            number = input.nextInt();
          
		  
		  
            if(number < 1){
                System.out.println("Error: Please Enter ONLY Positive Numbers");
                i--;
            }
            else{
                num[i] = number;
            }
            
			
            if (num[i] > j){
                j = num[i];
            }
        }
     
	 System.out.println("\nArray Contents:");
        System.out.println(Arrays.toString(num));
       
	   
        System.out.print("The Maximum Number Entered: " + j);
    }
}