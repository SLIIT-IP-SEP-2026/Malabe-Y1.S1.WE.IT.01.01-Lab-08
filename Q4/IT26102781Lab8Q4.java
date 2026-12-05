import java.util.Scanner;
public class IT26102781Lab8Q4{
    public static void main (String[] args){
        Scanner input=new Scanner(System.in);
        int[] studentsArray=new int[8];
        int i;
        boolean num=false;
        for(i=0;i<studentsArray.length;i++){
            System.out.print("Enter Student ID for Student "+(i+1)+":");
            studentsArray[i]=input.nextInt();
            if(studentsArray[i]<=0){
                System.out.println("Error: Please Enter ONLY Positive Numbers");
                i--;
            }
        }
        System.out.println();
        System.out.print("Enter a Student ID to Search: ");
        int stId=input.nextInt();
        for(i=0;i<studentsArray.length;i++){
            if (stId==studentsArray[i]){
                System.out.print("Student is Available");
                num=true;
            }
        }
        if(num==false){
            System.out.print("Student is Not Available");
        }
    }
}