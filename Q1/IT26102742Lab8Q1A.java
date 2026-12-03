import java.util.Scanner;
public class IT26102742Lab8Q1A{
	public static void main(String[] args){
		int myArray[] = new int[5];
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter 5 numbers : ");
		for (int i=0;i<myArray.length;i++){
			System.out.print("Enter Number "+(i+1)+" : ");
		    myArray[i] = scan.nextInt();
		}
		System.out.println("\nArray in Reverse Order: \n"+myArray[4]+" "+ myArray[3]+" " + myArray[2]+" "+ myArray[1]+" "+myArray[0]);
	}
}