import java.util.Scanner;
public class IT26102742Lab8Q3{
	public static void main(String[] args){
		int myArray[] = new int[6];
		int num;
		Scanner scan = new Scanner(System.in);
		for (int i=0;i<myArray.length;i++){
			System.out.print("Enter Number ("+(i+1)+"/6) : ");
		    num = scan.nextInt();
			if(num>0){
				myArray[i] = num;
			}
			else{
				System.out.println("Error: Please Enter ONLY Positive Numbers. ");
				System.out.print("Enter a Positive Number ("+(i+1)+"/6) : ");
		        num = scan.nextInt();
			myArray[i] = num;
			}
			
		}
		System.out.println("\nArray Contents: \n"+myArray[0]+" "+ myArray[1]+" " + myArray[2]+" "+ myArray[3]+" "+myArray[4]+" "+myArray[5]);
		int maxNum = 0;
		for (int j=0;j<myArray.length;j++){
			if(myArray[j]>maxNum){
				maxNum = myArray[j];
			}
		}	
	    System.out.println("The Maximum Number Entered:  "+maxNum);		
	}
}