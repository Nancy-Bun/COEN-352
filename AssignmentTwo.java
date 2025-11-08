public class AssignmentTwo {
    public static int[][] squareMatrixMultiplyRecursive(int[][] A, int[][] B) {
        int n = A.length; // Assume n is a power of 2

        // Base case
        if (n == 1) {
            return new int[][]{{A[0][0] * B[0][0]}};
        }

        int mid = n / 2;

        // Create submatrices for A
        int[][] A11 = new int[mid][mid];
        int[][] A12 = new int[mid][mid];
        int[][] A21 = new int[mid][mid];
        int[][] A22 = new int[mid][mid];

        //matrix B 
        int[][] B11 = new int[mid][mid];
        int[][] B12 = new int[mid][mid];
        int[][] B21 = new int[mid][mid];
        int[][] B22 = new int[mid][mid];

        for (int i = 0; i < mid; i++) {
            for (int j = 0; j < mid; j++) {
                A11[i][j] = A[i][j];
                A12[i][j] = A[i][j + mid];
                A21[i][j] = A[i + mid][j];
                A22[i][j] = A[i + mid][j + mid];

		//submatrices of B
                B11[i][j] = B[i][j];
                B12[i][j] = B[i][j + mid];
                B21[i][j] = B[i + mid][j];
                B22[i][j] = B[i + mid][j + mid];
            }
        }

        //submatrices of C
        int[][] C11 = matrixAdd(
                squareMatrixMultiplyRecursive(A11, B11),
                squareMatrixMultiplyRecursive(A12, B21));

        int[][] C12 = matrixAdd(
                squareMatrixMultiplyRecursive(A11, B12),
                squareMatrixMultiplyRecursive(A12, B22));

        int[][] C21 = matrixAdd(
                squareMatrixMultiplyRecursive(A21, B11),
                squareMatrixMultiplyRecursive(A22, B21));

        int[][] C22 = matrixAdd(
                squareMatrixMultiplyRecursive(A21, B12),
                squareMatrixMultiplyRecursive(A22, B22));

        // Combine results into full matrix
        int[][] C = new int[n][n];
        for (int i = 0; i < mid; i++) {
            for (int j = 0; j < mid; j++) {
                C[i][j] = C11[i][j];
                C[i][j + mid] = C12[i][j];
                C[i + mid][j] = C21[i][j];
                C[i + mid][j + mid] = C22[i][j];
            }
        }

        return C;
    }

    public static int[][] matrixAdd(int[][] X, int[][] Y) {
        int rows = X.length;
        int cols = X[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = X[i][j] + Y[i][j];
            }
        }

        return result;
    }

}


