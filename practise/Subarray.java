package practise;

import java.util.HashMap;

public class Subarray {

  public static void main(String[] args) {

    System.out.println("Subarray sum equal K");

    int[] arr = { 1, 2, 3, -3 };
    // { 1, 3, 6, 3 }
    bruteForce(arr, 3);
    subarraySum(arr, 3);

  }

  static int bruteForce(int[] arr, int k) {

    int count = 0;

    for (int i = 0; i < arr.length; i++) {

      int sum = 0;

      for (int j = i; j < arr.length; j++) {

        sum += arr[j];

        if (sum == k) {
          count++;
        }

      }

    }

    System.out.println("[BRUTE FORCE]");
    System.out.println("RESULT: " + count);

    return count;

  }

  static int subarraySum(int[] nums, int k) {

    HashMap<Integer, Integer> map = new HashMap<>();

    map.put(0, 1);

    int prefixSum = 0;
    int count = 0;

    for (int num : nums) {

      prefixSum += num;

      if (map.containsKey(prefixSum - k)) {
        count += map.get(prefixSum - k);
      }

      map.put(prefixSum,
          map.getOrDefault(prefixSum, 0) + 1);
    }

    System.out.println("\n[OPTIMAL SOLUTION]");
    System.out.print("RESULT: " + prefixSum);

    return count;
  }

}