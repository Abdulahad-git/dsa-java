public class Search2D {

  public static void main(String[] args) {

    int[][] matrix = {
        { 1, 2, 3 },
        { 4, 5, 6 },
        { 7, 8, 9 }
    };

    int target = 3;

    System.out.println(target + " exists: " + search(matrix, target));
    System.out.println(target + " exists (Binary Search): " + binarySearch(matrix, target));

  }

  // Time complexity O(n x m) - Search in 2D array
  static boolean search(int[][] matrix, int target) {

    for (int i = 0; i < matrix.length; i++) {
      for (int j = 0; j < matrix[0].length; j++) {
        if (matrix[i][j] == target) {
          return true;
        }
      }
    }

    return false;

  }

  // Binary Search - Time complexity O(n log m)

  static boolean binarySearch(int[][] matrix, int target) {

    for (int i = 0; i < matrix.length; i++) {

      int left = 0;
      int right = matrix[i].length - 1;

      while (left <= right) {

        int mid = (left + right) / 2;

        if (matrix[i][mid] == target) {
          return true;
        } else if (matrix[i][mid] < target) {
          left = mid + 1;
        } else if (matrix[i][mid] > target) {
          right = mid - 1;
        }

      }

    }

    return false;
  }

}
