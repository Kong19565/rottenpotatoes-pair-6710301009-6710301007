package th.ac.cdti.rottenpotatoes.domain;

/**
 * A Rotten Potatoes user with a validated name and email address.
 *
 * @param name the user's non-blank display name
 * @param email the user's email address containing {@code @}
 */
public record Moviegoer(String name, String email) {

  /**
   * Validates that the moviegoer's name is non-blank and email includes {@code @}.
   *
   * @throws IllegalArgumentException if {@code name} is null or blank, or if {@code email}
   *     is null or lacks {@code @}
   */
  public Moviegoer {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("name cannot be blank");
    }
    if (email == null || !email.contains("@")) {
      throw new IllegalArgumentException("email must contain @");
    }
  }
}
