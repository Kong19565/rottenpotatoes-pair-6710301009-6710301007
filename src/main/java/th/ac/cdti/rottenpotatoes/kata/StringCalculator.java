package th.ac.cdti.rottenpotatoes.kata;

/** String calculator kata: sums the numbers in a string separated by commas or newlines. */
public final class StringCalculator {

  private StringCalculator() {}

  /** Returns the sum of empty, single, or two comma-separated numbers. */
  public static int add(String numbers) {
    if (numbers.isEmpty()) {
      return 0;
    }
    if (numbers.contains(",")) {
      String[] parts = numbers.split(",");
      return Integer.parseInt(parts[0]) + Integer.parseInt(parts[1]);
    }
    return Integer.parseInt(numbers);
  }
}
