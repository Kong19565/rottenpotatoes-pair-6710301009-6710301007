package th.ac.cdti.rottenpotatoes.domain;

/**
 * MPAA film rating categories paired with their display labels.
 */
public enum Rating {
  G("G"), PG("PG"), PG13("PG-13"), R("R"), NC17("NC-17");

  private final String label;

  Rating(String label) {
    this.label = label;
  }

  public String label() {
    return label;
  }

  /**
   * Looks up the rating constant matching the exact display label.
   *
   * @param label the exact rating label, for example {@code "PG-13"}
   * @return the matching {@code Rating} constant
   * @throws IllegalArgumentException if no constant matches {@code label}
   */
  public static Rating fromLabel(String label) {
    for (Rating r : values()) {
      if (r.label.equals(label)) {
        return r;
      }
    }
    throw new IllegalArgumentException("unknown rating: " + label);
  }
}
