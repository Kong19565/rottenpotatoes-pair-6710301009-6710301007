package th.ac.cdti.rottenpotatoes.domain;

/**
 * A person who uses Rotten Potatoes to find and review movies.
 *
 * @param name the name, not blank
 * @param email the email address, which must contain {@code @}
 */
public record Moviegoer(String name, String email) {

  /**
   * Creates a moviegoer and checks the name and email.
   *
   * @throws IllegalArgumentException if {@code name} is null or blank, or {@code email} is null
   *     or has no {@code @}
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
