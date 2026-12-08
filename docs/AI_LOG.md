# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-09 | Kong19565 and Pongkarm | none (instructor sample draft) | findByRating draft and 2 tests | 4 tests from the Javadoc, 3 red on the draft; mutant caught; ./mvnw -B verify green | rejected 3 defects (null handling, sorting, mutable list) and null-accepting test; kept findByRatingReturnsMoviesWithThatRating |
