public class TransposeMatrix {

  public static void main(String[] args) {

    int[][] matrix = {
        { 1, 2, 3, 4 },
        { 4, 5, 6, 5 },
        { 7, 8, 9, 6 }
    };

    transpose(matrix);

  }

  static void transpose(int[][] matrix) {

    int[][] transposedMatrix = new int[matrix[0].length][matrix.length];

    for (int i = 0; i < matrix.length; i++) {
      for (int j = 0; j < matrix[i].length; j++) {
        transposedMatrix[j][i] = matrix[i][j];
      }
    }

    for (int i = 0; i < transposedMatrix.length; i++) {
      for (int j = 0; j < transposedMatrix[i].length; j++) {
        System.out.print(transposedMatrix[i][j] + " ");
      }
      System.out.println("");
    }

  }

}
