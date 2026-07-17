public class TwoDimensionalArray {

  public static void main(String[] args) {

    // Declaration 2D array
    int[][] arr = {
        { 1, 2, 3 },
        { 1, 2, 3 },
        { 1, 2, 3 }
    };

    arr[0][0] = 1;

    printRowWise(arr);

    System.out.println("-----------------------------------------------------\n");
    printColumnWise(arr);
  }

  static void printRowWise(int[][] arr) {

    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr[i].length; j++) {
        System.out.print(arr[i][j] + " ");
      }
      System.out.println("\n");
    }

  }

  static void printColumnWise(int[][] arr) {

    for (int i = 0; i < arr[0].length; i++) {
      for (int j = 0; j < arr.length; j++) {
        System.out.print(arr[j][i] + " ");
      }
      System.out.println("\n");
    }

  }

}
