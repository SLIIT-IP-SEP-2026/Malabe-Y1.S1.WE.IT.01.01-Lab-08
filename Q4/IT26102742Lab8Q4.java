import java.util.Scanner;
public class IT26102742Lab8Q4{
	public static void main(String[] args){
		int SIDArray[] = new int[8];
		int SID;
		int enteredID;
		Scanner scan = new Scanner(System.in);
		for (int i=0;i<SIDArray.length;i++){
			System.out.print("Enter Student ID for Student "+(i+1)+": ");
		    SID = scan.nextInt();
			if(SID>0){
				SIDArray[i] = SID;
			}
			else{
				System.out.println("Error: Please Enter ONLY Positive Numbers. ");
				System.out.print("Enter Student ID for Student "+(i+1)+": ");
		        SID = scan.nextInt();
			    SIDArray[i] = SID;
			}
			
		}
		System.out.print("\nEnter Student ID to Search:");
		enteredID = scan.nextInt();
		for (int j=0;j<SIDArray.length;j++){
			if(enteredID == SIDArray[j]){
			System.out.println("\nStudent is Available.");	
			return;
			}
		}	
	    System.out.println("\nStudent is Not Available.");		
	}
}