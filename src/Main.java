import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Main {

  static double averageOf(List<Integer> values) {
    double total = 0;
    for (double value : values) {
      total += value;
    }

    return total / (double) values.size();
  }

  public static void main(String[] args) {
    String userInput;
    List<Integer> list = new ArrayList<>();

    try (Scanner scanner = new Scanner(System.in)) {
      System.out.println(
        "Enter a list of numbers. Press enter to separate them. Enter \"Done\" when you're done."
      );
      while (
        !(userInput = scanner.nextLine()).matches("\\s*[Dd]one\\s*") &&
        list.size() < 30
      ) {
        try {
          list.add(Integer.parseInt(userInput));
        } catch (NumberFormatException e) {
          System.err.println("You must enter valid numbers.");
        }
      }
    }

    if (list.size() == 30) {
      System.out.println("Maximum list size reached.");
    }

    if (list.size() == 0) {
      System.err.println("Error: no numbers entered.");
      System.exit(1);
    }

    System.out.format("The average number is %.2f\n", averageOf(list));
  }
}
