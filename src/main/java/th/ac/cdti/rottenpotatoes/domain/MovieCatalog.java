package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * An immutable collection of movies supporting filtering, sorting, and title lookup.
 */
public final class MovieCatalog {
  private final List<Movie> movies;

  /**
   * Builds a catalog holding a defensive copy of the provided movies.
   *
   * @param movies the source list of movies to include
   */
  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
  }

  /**
   * Finds all movies matching the given rating, ordered by title ignoring case.
   *
   * @param rating the MPAA rating to filter by
   * @return an unmodifiable list of matching movies, ordered by title ignoring case
   */
  public List<Movie> byRating(Rating rating) {
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .sorted().toList();   // ใช้ compareTo ของ Movie
  }

  public List<String> titlesSorted() {
    return movies.stream().sorted().map(Movie::title).toList();
  }

  /**
   * Retrieves the most recently released movies up to the given limit.
   *
   * @param limit the maximum number of movies to include
   * @return up to {@code limit} movies ordered from newest to oldest release date
   */
  public List<Movie> newestFirst(int limit) {
    return movies.stream()
        .sorted(Comparator.comparing(Movie::releaseDate).reversed())
        .limit(limit).toList();
  }

  /**
   * Searches for a movie whose title matches the query ignoring case.
   *
   * @param title the movie title to search for
   * @return an {@code Optional} containing the first match, or empty if none is found
   */
  public Optional<Movie> findByTitle(String title) {
    return movies.stream()
        .filter(movie -> movie.title().equalsIgnoreCase(title))
        .findFirst();
  }
}
