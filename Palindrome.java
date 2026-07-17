public class Palindrome {

  public static void main(String[] args) {

    String label = "madam";

    System.out.println("[Method I ] Is '" + label + "' Palindrome: " + checkPalindrome1(label));
    System.out.println("[Method II] Is '" + label + "' Palindrome: " + checkPalindrome2(label));

  }

  static boolean checkPalindrome1(String s) {

    int left = 0;
    int right = s.length() - 1;

    while (left < right) {

      if (s.charAt(left) != s.charAt(right)) {
        return false;
      }

      left++;
      right--;

    }

    return true;

  }

  static boolean checkPalindrome2(String s) {

    StringBuilder string = new StringBuilder(s);
    String reversed = string.reverse().toString();

    return s.equals(reversed);
  }

}