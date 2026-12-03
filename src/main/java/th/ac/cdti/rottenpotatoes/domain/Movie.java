package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;
import java.util.Objects;

/**
 * A movie entry in the catalog, compared by title ignoring case.
 *
 * @param title the movie title with leading and trailing spaces stripped
 * @param rating the assigned MPAA rating
 * @param description an optional summary, defaulting to an empty string when null
 * @param releaseDate the release date, with a year of 1930 or later
 */
public record Movie(String title, Rating rating,
    String description, LocalDate releaseDate)
    implements Comparable<Movie> {

  /**
   * Validates required movie fields and normalizes the title and description.
   *
   * @throws NullPointerException if {@code title}, {@code rating}, or {@code releaseDate} is null
   * @throws IllegalArgumentException if {@code title} is blank or release year is before 1930
   */
  public Movie {                          // compact constructor
    Objects.requireNonNull(title, "title");
    Objects.requireNonNull(rating, "rating");
    Objects.requireNonNull(releaseDate, "releaseDate");
    if (title.isBlank()) {
      throw new IllegalArgumentException("title must not be blank");
    }
    if (releaseDate.getYear() < 1930) {
      throw new IllegalArgumentException("release year must be 1930 or later");
    }
    title = title.strip();
    description = description == null ? "" : description;
  }

  @Override
  public int compareTo(Movie other) {
    return title.compareToIgnoreCase(other.title);
  }
}
