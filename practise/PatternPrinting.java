package practise;

public class PatternPrinting {

  public static void main(String[] args) {

    int num = 10;
    printSquare(num);
    printRightTriangle(num);
    printRightTriangleNumbered(num);
    printUpSideDownRightTriangle(num);

  }

  static void printSquare(int n) {

    System.out.println("\nSQUARE PATTERN\n");

    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= n; j++) {
        System.out.print("* ");
      }
      System.out.println("");
    }

  }

  static void printRightTriangle(int n) {

    System.out.println("\nRIGHT TRIANGLE PATTERN\n");

    for (int i = 1; i <= n; i++) {

      for (int j = 1; j <= i; j++) {
        System.out.print("* ");
      }
      System.out.println("");

    }

  }

  static void printRightTriangleNumbered(int n) {

    System.out.println("\nRIGHT TRIANGLE NUMBERED PATTERN\n");

    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= i; j++) {
        System.out.print(j + " ");
      }
      System.out.println("");
    }

  }

  static void printUpSideDownRightTriangle(int n) {

    System.out.println("\nRIGHT TRIANGLE UPSIDE PATTERN\n");

    for (int i = n; i >= 1; i--) {

      for (int j = i; j >= 1; j--) {
        System.out.print("* ");
      }
      System.out.println("");

    }

  }

}
