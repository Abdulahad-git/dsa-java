package practise;

public class ArrayPractise {

  public static void main(String[] args) {

    int[] arr = { 1, 1, 2, 3, 4, 3 };
    int[] reversed = reverse(arr);

    System.out.print("Reversed Array: ");
    for (int i : reversed) {
      System.out.print(i + " ");
    }

    System.out.print("\nFrequency counter: ");

    int[] arr2 = { 1, 1, 2, 3, 4, 3 };
    int[] frequency = countFrequency(arr2);

    for (int i : frequency) {
      System.out.print(i + " ");
    }

    System.out.print("\nSecond Largest Number: ");
    int[] arr3 = { 5, 2, 42, 6, 66 };
    System.out.print(secondLargestNumber(arr3));

    rotateArray(arr3, 2, "left");
    rotateArray(arr3, 2, "right");

    int[] arr4 = { 1, 2, 0, 0, 0, 3, 4, 5, 0, 0, 6, 7, 0, 7 };
    moveZeroToEnd(arr4);

    int[] arr5 = { 1, -3, 2, 7 };
    int m = maximumSubArray(arr5);

  }

  static int[] reverse(int[] arr) {

    int left = 0;
    int right = arr.length - 1;

    while (left < right) {

      int temp = arr[right];
      arr[right] = arr[left];
      arr[left] = temp;

      left++;
      right--;

    }

    return arr;

  }

  static int[] countFrequency(int[] arr) {

    int[] frequency = new int[arr.length];

    for (int i = 0; i <= arr.length - 1; i++) {

      if (frequency[i] != 0) {
        continue;
      }

      for (int j = i + 1; j <= arr.length - 1; j++) {
        if (arr[i] == arr[j]) {
          frequency[j] = frequency[j] + 1;
        }
      }

    }

    return frequency;
  }

  static int secondLargestNumber(int[] arr) {

    int largest = Integer.MIN_VALUE;
    int Secondlargest = Integer.MIN_VALUE;

    // System.out.println(largest + " " + Secondlargest);

    for (int i : arr) {

      if (i > largest) {
        Secondlargest = largest;
        largest = i;
      } else if (i > Secondlargest && i != largest) {
        Secondlargest = i;
      }

    }

    return Secondlargest;

  }

  static int[] rotateArray(int[] arr, int rotation, String type) {

    System.out.print("\nRotate Array to the " + type + ": ");

    int k = 0;

    while (k < rotation) {

      if (type == "left") {

        int start = arr[0];

        for (int i = 0; i < arr.length - 1; i++) {
          arr[i] = arr[i + 1];
        }

        arr[arr.length - 1] = start;
        k++;

      } else if (type == "right") {

        int start = arr[arr.length - 1];

        for (int i = arr.length - 1; i > 0; i--) {
          arr[i] = arr[i - 1];
        }

        arr[0] = start;
        k++;

      }

    }

    for (int i : arr) {
      System.out.print(i + " ");
    }

    return arr;
  }

  static void moveZeroToEnd(int[] arr) {

    System.out.print("\nMove zeros to end: ");

    int k = 0;

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] != 0) {
        arr[k] = arr[i];
        k++;
      }
    }

    for (int i = k; i < arr.length; i++) {
      arr[i] = 0;
    }

    for (int i : arr) {
      System.out.print(i + " ");
    }

  }

  static int maximumSubArray(int[] arr) {

    int max = 0;
    int currentSum = arr[0];

    for (int i = 0; i < arr.length; i++) {

      currentSum += arr[i];

      if (currentSum > max) {
        max = currentSum;
      }

      if (currentSum < 0) {
        currentSum = 0;
      }

    }

    System.out.print("Maximum sub array sum (kadane's algorithm): ");
    System.out.println(max);

    return max;

  }

}