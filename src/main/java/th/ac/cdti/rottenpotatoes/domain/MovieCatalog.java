package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * A fixed list of movies that can be filtered, sorted and searched.
 */
public final class MovieCatalog {
  private final List<Movie> movies;

  /**
   * Creates a catalog from a copy of the given movies.
   *
   * @param movies the movies in the catalog
   */
  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
  }

  /**
   * Returns the movies with the given rating, sorted by title.
   *
   * @param rating the rating to keep
   * @return the matching movies, sorted by title ignoring case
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
   * Returns the newest movies first.
   *
   * @param limit the most movies to return
   * @return at most {@code limit} movies, newest release date first
   */
  public List<Movie> newestFirst(int limit) {
    return movies.stream()
        .sorted(Comparator.comparing(Movie::releaseDate).reversed())
        .limit(limit).toList();
  }

  /**
   * Finds a movie by its title, ignoring case.
   *
   * @param title the title to look for
   * @return the first movie with that title, or an empty Optional if there is none
   */
  public Optional<Movie> findByTitle(String title) {
    return movies.stream()
        .filter(movie -> movie.title().equalsIgnoreCase(title))
        .findFirst();
  }
}
