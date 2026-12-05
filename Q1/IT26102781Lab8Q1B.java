import java.util.Scanner;
public class IT26102781Lab8Q1B{
    public static void main (String[] args){
        Scanner input=new Scanner(System.in);
        int myArray[]=new int[5];
        int evenArray[]=new int[5];
        int i,j=0,k;
        for(i=0;i<=4;i++){
            System.out.print("Enter number "+(i+1)+": ");
            myArray[i]=input.nextInt();
            if ((myArray[i]%2)==0){
                evenArray[j]=myArray[i];
                j++;
            }
        }

        System.out.println("myArray Contents:");
        for(k=0;k<myArray.length;k++){
            System.out.print(myArray[k]+" ");
        }
        System.out.println();
        System.out.println("evenArray Contents:");
        for(k=0;k<evenArray.length;k++){
            System.out.print(evenArray[k]+" ");
        }
    }
}