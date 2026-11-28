// Import class
import java.util.Scanner;
import java.util.Arrays;
public class IT26102398Lab8Q1A{
    public static void main(String[] args){
        // Array
        int myArray[] = new int[5];
        int j = 1;
        System.out.println("Enter 5 Numbers: ");
        Scanner input = new Scanner(System.in);
        for(int i = 4; i >= 0; i--){
            // Loop number
            System.out.print("Enter number " + j + ": ");
            myArray[i] = input.nextInt();
            j++;
        }
        System.out.println("\nArray in Reverse Order:\n" + Arrays.toString(myArray));
    }
}