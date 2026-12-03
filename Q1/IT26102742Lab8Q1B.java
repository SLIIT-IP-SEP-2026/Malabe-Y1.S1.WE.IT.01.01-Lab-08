import java.util.Scanner;
public class IT26102742Lab8Q1B{
	public static void main(String[] args){
		int myArray[] = new int[5];
		int evenArray[] = new int[5];
		int evenCount=0;
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter 5 numbers : ");
		for (int i=0;i<myArray.length;i++){
			System.out.print("Enter Number "+(i+1)+" : ");
		    myArray[i] = scan.nextInt();
		}
		System.out.println("\nmyArray Contents: \n"+myArray[0]+" "+ myArray[1]+" " + myArray[2]+" "+ myArray[3]+" "+myArray[4]);
		for(int j=0;j<myArray.length;j++){
			if(myArray[j]%2==0){
				evenArray[evenCount]=myArray[j];
				evenCount= evenCount +1;
			}
		}
		System.out.println("\nevenArray Contents: \n"+evenArray[0]+" "+ evenArray[1]+" " + evenArray[2]+" "+ evenArray[3]+" "+evenArray[4]);
	}
}