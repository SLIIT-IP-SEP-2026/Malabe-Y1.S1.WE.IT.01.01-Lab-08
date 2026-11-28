// Import Class
import java.util.Arrays;
import java.util.Scanner;
public class IT26102398Lab8Q3{
    public static void main(String[] args){
        // Int Array[6]
        int num[] = new int[6];
        int number;
        // Max
        int j = 0;
        // Scanner Object
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < 6; i++){
            // Input Numbers
            System.out.print("Enter a Positive Number (" + (i + 1) + "/6): ");
            number = input.nextInt();
            // Break of Negatives and Zero
            if(number < 1){
                System.out.println("Error: Please Enter ONLY Positive Numbers");
                i--;
            }
            else{
                num[i] = number;
            }
            // Max
            if (num[i] > j){
                j = num[i];
            }
        }
        System.out.println("\nArray Contents:");
        System.out.println(Arrays.toString(num));
        // Max
        System.out.print("The Maximum Number Entered: " + j);
    }
}