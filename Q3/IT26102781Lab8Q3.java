import java.util.Scanner;
public class IT26102781Lab8Q3{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        int i,j;
        int[] array=new int[6];
        for(i=0; i<array.length;i++){
            System.out.print("Enter a positive number ("+(i+1)+"/6): ");
            array[i]=input.nextInt();
            if(array[i]<=0){
                System.out.println("Error: Please Enter Only Positive Numbers");
                i--;
            }
        }
        System.out.println();
        System.out.println("Array contents:");
        for(i=0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
        for(j=0;j<array.length;j++){
            if((array[j]>=array[0])&&(array[j]>=array[1])&&
                    (array[j]>=array[2])&&(array[j]>=array[3])&&
                    (array[j]>=array[4])&&(array[j]>=array[5]))
            {
                System.out.print("The Maximum Number Entered: "+array[j]);
            }
        }
    }
}