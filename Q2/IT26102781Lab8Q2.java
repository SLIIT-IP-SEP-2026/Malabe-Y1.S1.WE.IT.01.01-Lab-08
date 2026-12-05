public class IT26102781Lab8Q2{
    public static void main (String[] args){
        int i;
        int[] arrayA={10,20,30,40,50};
        int[] arrayB={34,67,12,89,12};
        int[] arrayC=new int[5];
        for(i=0;i<=4;i++){
            arrayC[i]=arrayA[i]+arrayB[i];
        }
        System.out.println();
        System.out.println("A Array Contents:");
        for(i=0;i<arrayA.length;i++){
            System.out.print(arrayA[i]+" ");
        } System.out.println("\n");
        System.out.println("B Array Contents:");
        for(i=0;i<arrayB.length;i++){
            System.out.print(arrayB[i]+" ");
        } System.out.println("\n");
        System.out.println("C Array Contents: (A+B)");
        for(i=0;i<arrayC.length;i++){
            System.out.print(arrayC[i]+" ");
        }
    }
}