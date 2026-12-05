import java.util.Arrays;
import java.util.Scanner;

	public class IT26102491Lab8Q4{
			public static void main(String[] args){
        
        int studentArray[] = new int[8];
        int id, search;
       
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < 8; i++){
          
            System.out.print("Enter Student ID for Student " + (i + 1) + ": ");
            id = input.nextInt();
     
            if(id < 1){
                System.out.println("Error: Please Enter ONLY Positive Numbers");
                i--;
            }
			
			
            else{
                studentArray[i] = id;
            }
        }
		
        System.out.print("Enter a Student ID to Search: ");
        search = input.nextInt();
        for(int j = 0; j < 8; j++){
			
            if(search == studentArray[j]){
                System.out.print("\nStudent is Available");
            }
      








	  }
    }
	
}