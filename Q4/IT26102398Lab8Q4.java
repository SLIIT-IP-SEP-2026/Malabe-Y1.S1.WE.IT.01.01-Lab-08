// Import Class
import java.util.Arrays;
import java.util.Scanner;
public class IT26102398Lab8Q4{
    public static void main(String[] args){
        // Array[8]
        int studentArray[] = new int[8];
        int id, search;
        // Scanner Object
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < 8; i++){
            // Input Numbers
            System.out.print("Enter Student ID for Student " + (i + 1) + ": ");
            id = input.nextInt();
            // Break of Negatives and Zero
            if(id < 1){
                System.out.println("Error: Please Enter ONLY Positive Numbers");
                i--;
            }
            else{
                studentArray[i] = id;
            }
        }
        System.out.print("\nEnter a Student ID to Search: ");
        search = input.nextInt();
        for(int j = 0; j < 8; j++){
            if(search == studentArray[j]){
                System.out.print("\nStudent is Available");
            }
        }
    }
}