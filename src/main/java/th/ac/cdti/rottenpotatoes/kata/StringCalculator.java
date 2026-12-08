package th.ac.cdti.rottenpotatoes.kata;

/** String calculator kata: sums the numbers in a string separated by commas or newlines. */
public final class StringCalculator {

  private StringCalculator() {}

  /** Returns the sum of numbers separated by commas or newlines. */
  public static int add(String numbers) {
    if (numbers.isEmpty()) {
      return 0;
    }
    String[] parts = numbers.split("[,\n]");
    int sum = 0;
    for (String part : parts) {
      sum += Integer.parseInt(part);
    }
    return sum;
  }
}
