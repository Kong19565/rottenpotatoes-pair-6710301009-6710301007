package th.ac.cdti.rottenpotatoes.domain;

/**
 * The MPAA ratings a movie can have, each with the label shown to users.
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
   * Returns the rating with the given label.
   *
   * @param label the label, such as {@code "PG-13"}
   * @return the rating whose label equals {@code label}
   * @throws IllegalArgumentException if no rating has that label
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
