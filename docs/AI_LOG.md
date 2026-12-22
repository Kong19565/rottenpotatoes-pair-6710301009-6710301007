# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-09 | Kong19565 and Pongkarm | none (instructor sample draft) | findByRating draft and 2 tests | 4 tests from the Javadoc, 3 red on the draft; mutant caught; ./mvnw -B verify green | rejected 3 defects (null handling, sorting, mutable list) and null-accepting test; kept findByRatingReturnsMoviesWithThatRating |
| 2026-12-22 | Kong19565 and Pongkarm | Claude Code (Claude Sonnet 5.5) | MoviesController handlers index, newForm and create | 3 slice tests green on the draft; running app: GET /movies/1 was 404 and the rating list showed only -- choose --; our 2 tests for these were red on the draft and green after our fix | kept index, newForm and create; added show and ratings |
| 2026-12-22 | Pongkarm | Antigravity (Gemini) | pasted lab-kit draft (task 5), ran Spring Boot app and curl checks (tasks 6 and 7c), added 2 slice tests in MoviesControllerTest (7a) and show/ratings in MoviesController (7b), drafted worksheet notes | verified with ./mvnw -B test (51 red->green, 53 red->green), git diff src/main, git log trailers, and live curl/grep outputs; reviewed and corrected 5.3 line numbers | kept verified code and test edits; corrected 5.3 notes |
