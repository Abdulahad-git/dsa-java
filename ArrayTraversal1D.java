public class ArrayTraversal1D {

  public static void main(String[] args) {

    int[] currenyDenominations = { 1, 2, 5, 10, 20, 50, 100, 200, 500, 2000 };

    // Basic Array Traversal | Time: O(n), Space: O(1)
    for (int i = 0; i < currenyDenominations.length; i++) {
      System.out.print(currenyDenominations[i] + " ");
    }

    // Find Maximum Element
    int max = currenyDenominations[0];
    for (int i = 1; i < currenyDenominations.length; i++) {
      if (max < currenyDenominations[i]) {
        max = currenyDenominations[i];
      }
    }
    System.out.println("\nMaximum Number: " + max);

    // Find Minimum Element
    int min = currenyDenominations[0];
    for (int i = 1; i < currenyDenominations.length; i++) {
      if (currenyDenominations[i] < min) {
        min = currenyDenominations[i];
      }
    }
    System.out.println("Minimum Number: " + min);

    // Sum of array elements
    int sum = 0;
    for (int i = 0; i < currenyDenominations.length; i++) {
      sum += currenyDenominations[i];
    }
    System.out.println("Sum of currencies: " + sum);

    // Count Even and Odd Numbers
    int odd = 0;
    int even = 0;
    for (int i = 0; i < currenyDenominations.length; i++) {
      if (currenyDenominations[i] % 2 == 0) {
        even++;
      } else {
        odd++;
      }
    }
    System.out.println("Even Count: " + even + " | Odd Count: " + odd);

    // Reverse Array Traversal
    for (int i = currenyDenominations.length - 1; i >= 0; i--) {
      System.out.print(currenyDenominations[i] + " ");
    }

    // Search an Element Linear Search
    int target = 20;
    boolean found = false;
    for (int i = 0; i < currenyDenominations.length; i++) {
      if (currenyDenominations[i] == target) {
        found = true;
        break;
      }
    }
    System.out.println("\nIs target " + target + " available: " + found);

    // Frequency of an Element
    int frequencyTarget = 20;
    int frequency = 0;

    for (int i = 0; i < currenyDenominations.length; i++) {
      if (frequencyTarget == currenyDenominations[i]) {
        frequency++;
      }
    }

    System.out.println("Frequency of Target: " + target + " is " + frequency);

    // Print elements greater than average

    int sumOfCurrency = 0;
    for (int i = 0; i < currenyDenominations.length; i++) {
      sumOfCurrency += currenyDenominations[i];
    }

    double average = sumOfCurrency / currenyDenominations.length;

    System.out.println("Average Curency: " + average);
    System.out.print("Greater than average: ");

    for (int i = 0; i < currenyDenominations.length; i++) {
      if (currenyDenominations[i] > average) {
        System.out.print(currenyDenominations[i] + " ");
      }
    }

  }

}
