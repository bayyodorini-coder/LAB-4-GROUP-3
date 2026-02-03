import java.util.Scanner;

public class DynamicMatrix {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Rows");
        int rows=scanner.nextInt();
        System.out.println("Columns");
        int columns=scanner.nextInt();
        int[][] matrix=new int[rows][columns];

        for (int i=0; i<rows; i++){
            for (int j=0; j<columns; j++){
            System.out.println("Enter value["+i+"]["+j+"j:");
            matrix[i][j]=scanner.nextInt();
        }
    }
        System.out.println("Matrix:");
        for (int[] row: matrix){
            for (int value: row){
                System.out.println(value+" ");
            }
            System.out.println();
            }
        }
}
