package practise;

public class TwoDArray {

  public static void main(String[] args) {

    int[][] arr = {
        { 1, 2, 3 },
        { 4, 5, 6 },
        { 7, 8, 9 }
    };

    int[][] arr2 = new int[3][3];

    arr2[0][0] = 1;
    arr2[0][1] = 2;
    arr2[0][2] = 3;
    arr2[1][0] = 4;
    arr2[1][1] = 5;
    arr2[1][2] = 6;
    arr2[2][0] = 4;
    arr2[2][1] = 5;
    arr2[2][2] = 6;

    System.out.println("[arr] 0: " + arr[0][0]);
    System.out.println("[arr2] 0: " + arr2[0][0]);

    System.out.println("[arr] total columns: " + arr.length);
    System.out.println("[arr] total rows: " + arr[0].length);

    traverse2DArray(arr);
    spiralPrint(arr);

  }

  static void traverse2DArray(int[][] arr) {

    System.out.println("[2D Array Traversal]: ");

    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr[0].length; j++) {
        System.out.print(arr[i][j] + " ");
      }
      System.out.println("");
    }

  }

  // static void spiralPrint(int[][] arr) {

  // int top = 0;
  // int right = arr[0].length - 1;
  // int bottom = arr.length - 1;
  // int left = 0;

  // while (top <= bottom && left <= right) {

  // for (int row = left; row <= right; row++) {
  // System.out.print(arr[top][row] + " ");
  // }
  // top++;

  // for (int col = top; col <= bottom; col++) {
  // System.out.print(arr[col][right] + " ");
  // }
  // right--;

  // if (top <= bottom) {
  // for (int row = right; row >= left; row--) {
  // System.out.print(arr[bottom][row] + " ");
  // }
  // bottom--;
  // }

  // // Left column
  // if (left <= right) {
  // for (int row = bottom; row >= top; row--) {
  // System.out.print(arr[row][left] + " ");
  // }
  // left++;
  // }
  // }

  // }

  static void transpose(int[][] arr) {

    int[][] matrix = new int[arr.length][arr[0].length];

    int rows = arr.length;
    int cols = arr[0].length;

    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < cols; j++) {
        arr[j][i] = matrix[i][j];
      }
    }

    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr[i].length; j++) {
        System.out.print(arr[i][j] + " ");
      }
      System.out.println();
    }
  }

  static void spiralPrint(int[][] matrix) {

    int top = 0;
    int bottom = matrix.length - 1;
    int right = matrix[0].length - 1;
    int left = 0;

    while (top <= bottom && left <= right) {

      for (int i = left; i <= right; i++) {
        System.out.print(matrix[top][i]);
      }
      top++;

      for (int j = top; j <= bottom; j++) {
        System.out.print(matrix[j][right]);
      }
      right--;

      if (top <= bottom) {
        for (int i = right; i >= left; i--) {
          System.out.print(matrix[bottom][i]);
        }
        bottom--;
      }

      if (left <= bottom) {
        for (int j = bottom; j >= top; j--) {
          System.out.print(matrix[j][left]);
        }
        left++;
      }

    }

  }

}
