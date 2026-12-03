public class IT26102742Lab8Q2{
	public static void main(String[] args){
		int A[] = {10,20,30,40,50};
	    int B[] = {34,67,12,89,12};
		int C[] = new int[5];
		System.out.println("A Array Contents: \n"+A[0]+" "+ A[1]+" " + A[2]+" "+ A[3]+" "+A[4]+"\n");
		System.out.println("B Array Contents: \n"+B[0]+" "+ B[1]+" " + B[2]+" "+ B[3]+" "+B[4]+"\n");
		for (int i=0;i<A.length;i++){
			C[i]=A[i]+ B[i];
		}
		System.out.println("C Array Contents (A+B): \n"+C[0]+" "+ C[1]+" " + C[2]+" "+ C[3]+" "+C[4]+"\n");
	}
}