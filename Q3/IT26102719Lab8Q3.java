import java.util.Scanner;

public class IT26102719Lab8Q3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[6];

        System.out.println("Enter 6 positive numbers:");
        for (int i = 0; i < numbers.length; i++) {
            while (true) {
                System.out.print("Enter positive number " + (i + 1) + ": ");
                int input = scanner.nextInt();

                if (input > 0) {
                    numbers[i] = input;
                    break;
                } else {
                    System.out.println("Error: Please enter ONLY positive numbers.");
                }
            }
        }

        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("\nArray Contents:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println("\nThe Maximum number entered: " + max);

        scanner.close();
    }
}