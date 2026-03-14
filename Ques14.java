import java.util.Scanner;

public class Ques14 {
    public class MatrixIdentityCheck {

        public static boolean isIdentical(int A[][], int B[][], int rows, int cols) {

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {

                    if (A[i][j] != B[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            int rows = 4;
            int cols = 4;

            int A[][] = new int[rows][cols];
            int B[][] = new int[rows][cols];

            // Input Matrix A
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    A[i][j] = sc.nextInt();
                }
            }

            // Input Matrix B
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    B[i][j] = sc.nextInt();
                }
            }

            if (isIdentical(A, B, rows, cols))
                System.out.println("Matrices are identical");
            else
                System.out.println("Matrices are not identical");
        }
    }
}