public class StringBasic {

  public static void main(String[] args) {

    // This String is stored in SCP (String constant pool)
    String greet = "Hello";
    System.out.println(greet);

    // This is stored in Heap Memory
    String greet2 = new String("Hello");
    System.out.println("SCP: " + greet2);

    // String Comparison
    System.out.println(greet == greet2);

    // .equals Comparison
    System.out.println(greet.equals(greet2));

    for (char s : greet.toCharArray()) {
      System.out.print(s + " ");
    }

    System.out.println(greet.contains("World"));

    System.out.println(greet.indexOf('o'));

    System.out.println(greet.lastIndexOf('o'));

    /*
     * Important Note
     * 
     * == compares memory reference, JVM is point a variable to existing value if
     * its already memory
     * .equals() → compares content
     */

  }

}