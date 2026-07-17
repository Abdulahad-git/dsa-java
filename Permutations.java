import java.util.*;

public class Permutations {

  public static void main(String[] args) {

    int[] arr = { 1, 2, 3 };
    List<List<Integer>> result = new ArrayList<>();

    permute(arr, 0, result);

    System.out.println(result);

  }

  static void permute(int[] arr, int index, List<List<Integer>> result) {

    if (index == arr.length) {

      List<Integer> list = new ArrayList<>();

      for (int i : arr) {
        list.add(i);
      }

      result.add(list);
      return;
    }

    for (int i = index; i < arr.length; i++) {
      swap(arr, index, i); // Choose
      permute(arr, index + 1, result); // Explore
      swap(arr, index, i); // Undo (Backtrack)
    }

  }

  static void swap(int[] arr, int i, int j) {
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
  }

}