public class ReverseWords {

  public static void main(String[] args) {

    System.out.println(reverseWords1("Abdul Ahad"));

  }

  // Using .split90 and .trim()
  static String reverseWords1(String s) {

    String[] words = s.trim().split("\\s+");
    StringBuilder reversedString = new StringBuilder("");

    for (int i = words.length - 1; i >= 0; i--) {
      reversedString.append(words[i]);
      if (i != 0) {
        reversedString.append(" ");
      }
    }

    System.out.println(reversedString.toString());

    return reversedString.toString();
  }

  // Without .split()
  static void reverseWords2(String s) {

    // "Hello World"-> "H","e","l","l","o"," ","W","o","r","l","d"

    int i = s.length() - 1;
    StringBuilder words = new StringBuilder();

    while (i >= 0) {

      while (i >= 0 && s.charAt(i) == ' ') { // This is to avoid the whitespaces
        i--;
      }

      int j = i; // store the i index , which is the index we have a character

      while (i >= 0 && s.charAt(i) != ' ') {
        i--; // iterating until we encounter a whitespace
      }

      // now we have a start and end index of a word in the string

      words.append(s.substring(i + 1, j + 1));
      words.append(" ");

    }

    System.out.println(words);

  }

}
