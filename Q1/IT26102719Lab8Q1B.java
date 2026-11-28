import java.util.Scanner;

public class IT26102719Lab8Q1B {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] myArray = new int[5];
        int evenCount = 0;

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < myArray.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            myArray[i] = scanner.nextInt();
            if (myArray[i] % 2 == 0) {
                evenCount++;
            }
        }

        int[] evenArray = new int[evenCount];
        int evenIndex = 0;
        for (int num : myArray) {
            if (num % 2 == 0) {
                evenArray[evenIndex++] = num;
            }
        }

        System.out.println("\nEven numbers in evenArray:");
        if (evenArray.length == 0) {
            System.out.println("No even numbers entered.");
        } else {
            for (int evenNum : evenArray) {
                System.out.print(evenNum + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}