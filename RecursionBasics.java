public class RecursionBasics {

  public static void main(String[] args) {
    printNumbers(10);

    int n = 2;
    System.out.println("Factorial (" + n + ") : " + factorial(3));
    System.out.println("Fibonacci (" + n + ") : " + fib(n));
    System.out.println("Sum of Digits: " + sumOfDigits(123));
    System.out.println(reverse("hello"));

  }

  static void printNumbers(int n) {

    // base case
    if (n == 0) {
      return;
    }

    printNumbers(n - 1); // recursive call

    System.out.println(n); // work

  }

  static int factorial(int n) {

    // System.out.println(n + " value passed");

    if (n == 1) { // base case
      return 1;
    }

    return n * factorial(n - 1); // recursive call

  }

  static int fib(int n) {

    if (n == 0) {
      return 0;
    }

    if (n == 1) {
      return 1;
    }

    return fib(n - 1) + fib(n - 2);

  }

  static int sumOfDigits(int n) {
    if (n == 0) {
      return 0; // base case
    }

    return (n % 10) + sumOfDigits(n / 10);
  }

  static String reverse(String str) {
    if (str.isEmpty()) {
      return str; // base case
    }
    System.out.println(str.substring(1));

    return reverse(str.substring(1)) + str.charAt(0);

  }

}