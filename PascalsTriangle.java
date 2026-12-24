
public class PascalsTriangle {
    public static void main(String[] args) {

        int rows = 5;

        int[][] triangle = new int[rows][rows];

        // Generate Pascal's Triangle
        for (int i = 0; i < rows; i++) {

            for (int j = 0; j <= i; j++) {

                // First and last element is always 1
                if (j == 0 || j == i) {
                    triangle[i][j] = 1;
                }
                else {
                    // Sum of two elements from previous row
                    triangle[i][j] =
                        triangle[i - 1][j - 1] +
                        triangle[i - 1][j];
                }
            }
        }

        // Print Pascal's Triangle
        for (int i = 0; i < rows; i++) {

            for (int j = 0; j <= i; j++) {
                System.out.print(triangle[i][j] + " ");
            }

            System.out.println();
        }
    }
}
