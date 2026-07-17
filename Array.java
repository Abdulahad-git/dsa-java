import java.util.Scanner;

public class Array {

  public static void main(String[] args) {

    // Direct initialization
    int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
    byte[] ages = { 127, 1, -127 };
    char[] charArr = { 'c', 'h', 'a', 'l', 'o' };
    boolean[] booleanArr = { true, false, false, true };
    String[] stringArr = { "ZOHO", "TCS", "CTS", "SIEORA", "GOOGLE" };
    float[] floatArray = { 8.9986F, 45.56F };
    double[] doubleArray = { 100.123, 23.33 };

    // Using new
    int[] ids = new int[2];

    // accessing array

    ids[0] = 2001;
    ids[1] = 2002;

    System.out.println(ids[0]);

    // Array length .length is a property
    System.out.println("Total Id's count : " + " " + ids.length);

    for (int i = 0; i < ids.length; i++) {
      System.out.println("ID : " + ids[i]);
    }

    System.out.println("\nFor Each Loop!!!");
    // For Each Loop
    for (int i : ids) {
      System.out.println("ID: " + i);
    }

    System.out.println("\nEnter the size of array: ");

    Scanner sc = new Scanner(System.in);

    int iteration = sc.nextInt();

    int[] arr2 = new int[iteration];

    for (int i = 0; i < iteration; i++) {
      System.out.print("Enter a value: ");
      arr2[i] = sc.nextInt();
    }

    System.out.println("Value you have entered:");

    for (int i : arr2) {
      System.out.print(i + ", ");
    }

  }

}