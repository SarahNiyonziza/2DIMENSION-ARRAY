public class MatrixMultiplication {
 public static void main(String[] args) {
    // Example matrices
     int[][] A = {
             {1, 2, 7},
            {4, 4, 6}
       };

      int[][] B = {
                {9, 8},
               {9, 10},
              {2, 12}
      };
        // Dimensions
       int rowsA = A.length;
       int colsA = A[0].length;
        int rowsB = B.length;
        int colsB = B[0].length;

        // Checking if it works
        if (colsA != rowsB) {

            System.out.println("Matrix multiplication not possible!");
            return;
        }


        int[][] C = new int[rowsA][colsB];

        // Matrix multiplication
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        // showing result
        System.out.println("Resultant Matrix:");
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
   }
}