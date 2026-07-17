public class ZerosToEnd {

  public static void main(String[] args) {

    int[] arr = { 0, 1, 0, 3, 0, 12, 0 };
    int[] refined = zerosToEnd(arr);

    for (int i : refined) {
      System.out.print(i + " ");
    }

  }

  static int[] zerosToEnd(int[] arr) {

    int index = 0;

    for (int i = 0; i < arr.length; i++) {

      if (arr[i] != 0) {
        arr[index] = arr[i];
        index++;
      }

    }

    while (index < arr.length) {
      arr[index] = 0;
      index++;
    }

    return arr;

  }

}
