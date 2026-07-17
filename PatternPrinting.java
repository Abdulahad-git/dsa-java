public class PatternPrinting {

  public static void main(String[] args) {

    printSquare(10);
    rightAngledTriangle(10);
    numberTriangleRight(10);
    trianglePattern(4);
    squareBorder(6);
  }

  static void printSquare(int n) {

    System.out.println("Square Pattern ");

    for (int i = 0; i < n; i++) {
      for (int j = 0; j < n; j++) {
        System.out.print("* ");
      }
      System.out.println();
    }

  }

  static void rightAngledTriangle(int n) {

    System.out.println("\nTriangle Pattern ");

    int j = 1;

    while (j <= n) {

      for (int i = 0; i < j; i++) {
        System.out.print("* ");
      }
      System.out.println("\n");
      j++;

    }

  }

  static void numberTriangleRight(int n) {

    System.out.println("\nNumber Triangle Pattern ");

    int l = 1;

    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= l; j++) {
        System.out.print(j + " ");
      }
      System.out.println();
      l++;
    }

  }

  static void trianglePattern(int n) {

    System.out.println("\nTriangle Pattern ");

    for (int i = 1; i <= n; i++) {

      for (int j = 1; j <= n - i; j++) {
        System.out.print(" ");
      }

      for (int k = 1; k <= i * 2 - 1; k++) {
        System.out.print("*");
      }

      System.out.println("");

    }

  }

  static void squareBorder(int n) {

    System.out.println("\nSquare Border Pattern ");

    for (int i = 1; i <= n; i++) {

      for (int j = 1; j <= n; j++) {

        if (j == 1 || j == n || i == 1 || i == n) {
          System.out.print("* ");
        } else {
          System.out.print("  ");
        }

      }

      System.out.println();

    }

  }

}