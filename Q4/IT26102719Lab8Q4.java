import java.util.Scanner;

public class IT26102719Lab8Q4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] studentsArray = new int[8];

        for (int i = 0; i < studentsArray.length; i++) {
            while (true) {
                System.out.print("Enter Student ID for Student" + (i + 1) + ": ");
                int id = scanner.nextInt();

                if (id > 0) {
                    studentsArray[i] = id;
                    break;
                } else {
                    System.out.println("Error: Student ID must be a positive number greater than 0.");
                }
            }
        }

        System.out.print("\nEnter a Student ID to search: ");
        int searchId = scanner.nextInt();

        boolean isFound = false;
        for (int studentId : studentsArray) {
            if (studentId == searchId) {
                isFound = true;
                break;
            }
        }

        if (isFound) {
            System.out.println("Student is Available");
        } else {
            System.out.println("Student is Not Available");
        }

        scanner.close();
    }
}