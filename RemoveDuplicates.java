import java.util.*;

public class RemoveDuplicates {

  public static void main(String[] args) {

    int[] elements = { 50, 7, 7, 4, 1, 88, 8, 3, 2 };

    removeDupWithHashSet(elements);
    removeDupWithLinkedHashSet(elements);
    removeDuplicates(elements);
    removeDuplicatesInString("Hello");

  }

  // Removing duplicates from an array using Hashset Class
  static void removeDupWithHashSet(int[] arr) {

    Set<Integer> set = new HashSet<>();

    for (int i : arr) {
      set.add(i);
    }

    System.out.println("[HASH SET] " + set);

  }

  // Removing duplicates from an array using Linked Hash Set Class
  static void removeDupWithLinkedHashSet(int[] arr) {

    Set<Integer> set = new LinkedHashSet<>();

    for (int i : arr) {
      set.add(i);
    }

    System.out.println("[LINKED HASH SET] " + set);

  }

  // Remove Duplicates Sorted No Built in Classes
  static void removeDuplicates(int[] arr) {

    int j = 0;

    for (int i = 1; i < arr.length; i++) {

      if (arr[j] != arr[i]) {
        j++;
        arr[j] = arr[i];
      }

    }

    System.out.print("[REMOVE DUPLICATES] ");
    for (int i = 0; i <= j; i++) {
      System.out.print(arr[i] + " ");
    }

  }

  static void removeDuplicatesInString(String str) {

    String s = "";

    for (int i = 0; i < str.length(); i++) {

      if (s.indexOf(str.charAt(i)) == -1) {
        s += str.charAt(i);
      }

    }

    System.out.println("\n[STRING WITHOUT DUPLICATES] " + s);

  }

}