import java.util.Arrays;

	public class IT26102526Lab8Q2{
		public static void main(String[] args){
        
        int A[] = {10, 20, 30, 40, 50};
        int B[] = {34, 67, 12, 89, 12};
        int C[] = new int[5];
        
		
        System.out.println("\nA Array Contents: ");
        System.out.println(Arrays.toString(A) + "\n");
        System.out.println("\nB Array Contents: ");
        System.out.println(Arrays.toString(B) + "\n");
		
        for(int i = 0; i < 4; i++){
            C[i] = A[i] + B[i];
        }
		
		
        System.out.println("\nC Array Contents (A + B): ");
        System.out.println(Arrays.toString(C) + " ");
   








   }
}

