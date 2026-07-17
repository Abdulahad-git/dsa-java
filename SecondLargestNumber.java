public class SecondLargestNumber {

  public static void main(String[] args) {

    int[] randomNumbers = { 12, 34, 56, 23, 45, 88 };
    int secondLargestNumber = findSecondLargestNumber(randomNumbers);

    System.out.println("second largest number in the array: " + secondLargestNumber);

  }

  static int findSecondLargestNumber(int[] arr) {

    int Largest = Integer.MIN_VALUE;
    int SecondLargest = Integer.MIN_VALUE;

    for (int element : arr) {

      if (element > Largest) {
        SecondLargest = Largest;
        Largest = element;
      } else if (element > SecondLargest && element != Largest) {
        SecondLargest = element;
      }

    }

    return SecondLargest;

  }

}
