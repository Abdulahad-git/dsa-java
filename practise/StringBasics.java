package practise;

public class StringBasics {

  public static void main(String[] args) {

    String user = "Abdul ahad J";
    String object = new String("Abdul ahad J");

    System.out.println("Person: " + user);
    System.out.println("object: " + object);
    System.out.println("Equals '==' operator : " + (user == object));
    System.out.println("Equals .equals() method: " + user.equals(object));

    System.out.println("Print as character array");
    for (char i : user.toCharArray()) {
      System.out.println(i);
    }

    System.out.println("Check if string (Abdul ahad J) contains 'ahad': " + user.contains("ahad"));

    System.out.println("Index Of (d): " + user.indexOf("d"));

    System.out.println("Last Index Of (d): " + user.lastIndexOf("d"));

  }

}
