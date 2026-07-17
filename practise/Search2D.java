package practise;

public class Search2D {

  public static void main(String[] args) {

    int[][] matrix = {
        { 12, 45, 66 },
        { 23, 55, 88 },
        { 44, 76, 23 }
    };
    int target = 55;

    System.out.println("[search-2d-matrix] : " + target);
    System.out.println(search2DMatrix(matrix, target));

  }

  static boolean search2DMatrix(int[][] matrix, int target) {

    for (int row = 0; row < matrix.length; row++) {

      for (int col = 0; col < matrix[row].length; col++) {

        if (matrix[row][col] == target) {
          return true;
        }

      }

    }

    return false;

  }

}
