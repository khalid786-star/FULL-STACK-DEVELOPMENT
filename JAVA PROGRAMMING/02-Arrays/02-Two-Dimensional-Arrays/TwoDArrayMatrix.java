// Purpose: Add two 2x2 matrices using a two-dimensional Java array.
public class TwoDArrayMatrix {
    public static void main(String[] args) {
        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = {{5, 6}, {7, 8}};
        int[][] sum = new int[2][2];

        System.out.println("=== Two-Dimensional Array (Matrix Sum) ===");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                sum[i][j] = a[i][j] + b[i][j];
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
    }
}
/* Expected Output:
=== Two-Dimensional Array (Matrix Sum) ===
6 8
10 12
*/
