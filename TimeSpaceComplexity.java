public class TimeSpaceComplexity {

  // Time complexity
  // Types of notations O(1), O(n), O(n²) O(log n), O(n log n)

  // O(1) — Constant Time
  int getFirst(int[] arr) {
    return arr[0];
  }

  // O(n) — Linear Time
  void printArray(int[] arr) {

    for (int i = 0; i < arr.length; i++) {
      System.out.println(i);
    }

  }

  // O(n²) — Quadratic Time
  void printPairs(int[] arr) {

    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr.length; j++) {
        System.out.println(arr[i] + " " + arr[j]);
      }
    }

  };

  // O(log n) — Logarithmic Time
  int binarySearch(int[] arr, int target) {

    int low = 0, high = arr.length - 1;

    while (low < high) {

      int mid = low + high;

      if (arr[mid] == target)
        return arr[mid];
      else if (arr[mid] < target)
        low = mid + 1;
      else
        high = mid - 1;

    }

    return -1;

  }

  // O(n log n)
  // Arrays.sort(arr); // Uses O(n log n)
  // two for loops and one loop reduces size by half in each duration

}