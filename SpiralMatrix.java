public class SpiralMatrix {

  public static void main(String[] args) {

    int[][] arr = {
        { 1, 2, 3, 1 },
        { 4, 5, 6, 2 },
        { 7, 8, 9, 3 },
        { 1, 2, 3, 4 },

    };

    printSpiralMatrix(arr);

  }

  static void printSpiralMatrix(int[][] matrix) {

    int top = 0;
    int right = matrix[0].length - 1;
    int bottom = matrix.length - 1;
    int left = 0;

    while (top <= bottom && left <= right) {

      for (int i = left; i <= right; i++) {
        System.out.print(matrix[top][i] + " ");
      }
      top++;

      for (int i = top; i <= bottom; i++) {
        System.out.print(matrix[i][right] + " ");
      }
      right--;

      if (top <= bottom) {
        for (int i = right; i >= left; i--) {
          System.out.print(matrix[bottom][i] + " ");
        }
        bottom--;
      }

      if (left <= right) {

        for (int i = bottom; i >= top; i--) {
          System.out.print(matrix[i][left] + " ");
        }
        left++;

      }

    }

  }

}