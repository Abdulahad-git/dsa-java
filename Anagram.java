import java.util.Arrays;

public class Anagram {

  /*
   * Anagram :-
   * They contain the same characters
   * Same frequency
   * Order does NOT matter
   */

  public static void main(String[] args) {

    System.out.println("Is Anagram: " + isAnagramManualWay("xqw", "xqw"));

    printAsciiCharacters(124);
  }

  static boolean isAnagramUsingArrays(String s1, String s2) {

    char[] arr1 = s1.toCharArray();
    char[] arr2 = s2.toCharArray();

    Arrays.sort(arr1);
    Arrays.sort(arr2);

    return Arrays.equals(arr1, arr2);

  }

  static boolean isAnagramManualWay(String s1, String s2) {

    if (s1.length() != s2.length())
      return false;

    int[] freq = new int[26];

    for (int i = 0; i < s1.length(); i++) {
      System.out.println(s1.charAt(i) - 'a');
      System.out.println(s2.charAt(i) - 'a');

      freq[s1.charAt(i) - 'a']++;
      freq[s2.charAt(i) - 'a']--;

      System.out.println(s1.charAt(i) - 'a');
      System.out.println(s2.charAt(i) - 'a');
    }

    for (int i : freq) {
      System.out.print(i + " ");
    }

    for (int count : freq) {
      if (count != 0)
        return false;
    }

    return true;

  }

  static void printAsciiCharacters(int target) {

    for (int i = 0; i <= target; i++) {
      System.out.print(i + " :" + (char) i + " \n");
    }

  }
}