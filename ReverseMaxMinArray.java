public class ReverseMaxMinArray {

  public static void main(String[] args) {

    int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 0 };

    printArray(arr);
    revereArray(arr);
    printArray(arr);

    System.out.println("Maximum Number:  " + maximumNumber(arr) + " Minimum Number: " + minimumNumber(arr));

  }

  static void printArray(int[] arr) {
    System.out.println("\nPrinting Array...");
    for (int i : arr) {
      System.out.println(i);
    }
  }

  // Time: O(n) , Space: O(1)
  static int[] revereArray(int[] arr) {

    int start = 0;
    int end = arr.length - 1;

    while (start < end) {

      int temp = arr[start];

      arr[start] = arr[end];
      arr[end] = temp;

      start++;
      end--;

    }

    return arr;

  }

  // Time: O(1) , Space: O(n)
  static int maximumNumber(int[] arr) {

    int max = arr[0];

    for (int i = 0; i < arr.length; i++) {

      if (max < arr[i]) {
        max = arr[i];
      }

    }

    return max;

  }

  // Time: O(1) , Space: O(n)
  static int minimumNumber(int[] arr) {

    int min = arr[0];

    for (int i = 0; i < arr.length; i++) {

      if (arr[i] < min) {
        min = arr[i];
      }

    }

    return min;

  }

}