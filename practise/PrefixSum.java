package practise;

public class PrefixSum {

  public static void main(String[] args) {

    int[] arr = { 1, 2, 3, 4, 5, 6 };
    System.out.println("Sum array using prefix sum: " + prefixSum(0, 1, arr));

  }

  static int[] prefix(int[] arr) {

    int[] prefix_arr = new int[arr.length];

    prefix_arr[0] = arr[0];

    for (int i = 1; i < arr.length; i++) {
      prefix_arr[i] = prefix_arr[i - 1] + arr[i];
    }

    System.out.print("Prefix Array: ");

    for (int i : prefix_arr) {
      System.out.print(i + " ");
    }

    System.out.println();

    return prefix_arr;

  }

  static int prefixSum(int l, int r, int[] arr) {

    int[] prefix_arr = prefix(arr);
    if (l == 0)
      return prefix_arr[r];
    else
      return prefix_arr[r] - prefix_arr[l - 1];

  }

}
