import java.util.Scanner;
public class IT26102781Lab8Q1A{
    public static void main (String[] args){
        int myArray[]=new int[5];
        Scanner input=new Scanner(System.in);
        int i,j;
        for(i=0;i<=4;i++){
            System.out.print("Enter number "+(i+1)+": ");
            myArray[i]=input.nextInt();
        }
        System.out.println("Array in Reverse Order: ");
        for(j=4;j>=0;j--){
            System.out.print(myArray[j]+" ");
        }
    }
}