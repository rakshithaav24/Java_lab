import java.util.Scanner;

public class MatrixAddition1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of matrices:");
        int m = sc.nextInt();

        System.out.print("Enter number of rows:");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns:");
        int cols = sc.nextInt();

        int[][] sum = new int[rows][cols];

        for (int k = 1; k <= m; k++) {

            System.out.println("Enter elements of matrix " + k);

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {

                    sum[i][j] = sum[i][j] + sc.nextInt();

                }
            }
        }

        System.out.println("Sum of Matrices:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                System.out.print(sum[i][j] + " ");

            }

            System.out.println();
        }

        sc.close();
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> origin/main
