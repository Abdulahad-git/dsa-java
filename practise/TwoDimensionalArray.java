package practise;

public class TwoDimensionalArray {

  public static void main(String[] args) {

    int[][] arr = new int[10][10];
    arr[0][0] = 100;

    int[][] arr2 = {
        { 1, 2, 3 },
        { 4, 5, 6 },
        { 7, 8, 9 }
    };

    System.out.println(arr[0][0]);
    System.out.println(arr2[2][2]);
    printColumnWise(arr2);
    printRowWise(arr2);

  }

  static void printColumnWise(int[][] arr) {

    System.out.println("Print Multidimensional Array row wise: ");

    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr[i].length; j++) {
        System.out.print(arr[i][j] + " ");
      }
      System.out.println("");
    }

  }

  static void printRowWise(int[][] arr) {
    System.out.println("Print Multidimensional Array Column wise: ");
    for (int i = 0; i < arr[0].length; i++) {
      for (int j = 0; j < arr.length; j++) {
        System.out.print(arr[j][i] + " ");
      }
      System.out.println("");
    }
  }

}