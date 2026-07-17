public class Strings {

  public static void main(String[] args) {

    // String is immutable, Stored in String Pool or SCP
    String s = "Hello";
    s += " World"; // This creates a new object and old object goes in to Garbage

    // this creates a new 1000 objects, not efficient O(n^2), because it internally
    // does append() to the previous object
    for (int i = 1; i < 1000; i++) {
      s += " " + i;
    }

    // String builder is mutable, fast and stored in heap memory
    StringBuilder s1 = new StringBuilder("Hi");
    s1.append(" Bro");

    String s2 = "hi";
    String s3 = "hi";

    // this will print true as it compare the memory address of this objects, Stored
    // in String Pool
    System.out.println(s2 == s3);

    String s4 = new String("hello");
    String s5 = new String("hello");

    System.out.println(s4 == s5); // This prints false as it compares the object in Heap memory

    /*
     * String is non primitive data type its values is stored in String Pool, so
     * when == does this operation it will compare the memry address and returns
     * true.
     * same values of two variables will be mapped to the memory address in string.
     * 
     * In int when we does == operation it compares the values as it is primitive
     * data type. By default when we == does this for objects they wil be compared
     * using memory addresses
     */

  }

}
