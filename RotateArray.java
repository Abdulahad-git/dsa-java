public class RotateArray {

  public static void main(String[] args) {

    int[] elements = { 11, 13, 55, 67 };
    int k = 2;

    for (int i : elements) {
      System.out.print(i + " ");
    }

    printArray(rotateArrayLeft(elements, k), "\nLeft Array Rotation:");
    printArray(rotateArrayRight(elements, k), "\nRight Array Rotation:");

  }

  static int[] rotateArrayRight(int[] arr, int k) {

    while (0 < k) {

      int start = arr[arr.length - 1];

      for (int i = arr.length - 1; i > 0; i--) {
        arr[i] = arr[i - 1];
      }

      arr[0] = start;
      k--;

    }

    return arr;
  }

  static int[] rotateArrayLeft(int[] arr, int k) {

    while (0 < k) {

      int start = arr[0];

      for (int i = 0; i < arr.length - 1; i++) {
        arr[i] = arr[i + 1];
      }

      arr[arr.length - 1] = start;
      k--;

    }

    return arr;
  }

  static void printArray(int[] arr, String text) {
    System.out.println(text);
    for (int i : arr) {
      System.out.print(i + " ");
    }
  }

}
