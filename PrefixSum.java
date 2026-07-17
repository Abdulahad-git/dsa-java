public class PrefixSum {

  public static void main(String[] args) {

    int[] arr = { 1, 2, 3, 4, 5 };
    System.out.println(sumTillSpecificIndex(arr, 5));

    int[] arr2 = { 2, 4, 6, 8, 10 };
    int n = arr2.length;

    int[] prefix = new int[n];
    prefix[0] = arr[0];

    for (int i = 1; i < n; i++) {
      prefix[i] = prefix[i - 1] + arr2[i];
    }

    int l = 1, r = 3;
    int sum;

    if (l == 0) {
      sum = prefix[r];
    } else {
      sum = prefix[r] - prefix[l - 1];
    }

    System.out.println(sum);

  }

  // This method is super expensive as it requires more calculation
  static int sumTillSpecificIndex(int[] arr, int count) {

    int sum = arr[0];

    for (int i = 1; i < count; i++) {

      sum = sum + arr[i];

    }

    return sum;
  }

}