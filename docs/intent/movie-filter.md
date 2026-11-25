# Intent: Let parents quickly find movies their kids can watch
Author: Kong19565 and Pongkarm, for the customer proxy (a parent of an 8-year-old). Status: draft.

## Problem
Right now, when a parent wants to pick a movie for their 8-year-old, they have to open each movie one by one just to check its rating.
Because the movie list is so long, finding a movie takes way too much time.

## Proposed outcome
Parents can pick a rating themselves and see only the movies with that rating, without having to open every single movie.
When browsing the full list, newer movies show up at the top first.

## Affected users and systems
Parents first, then every moviegoer. The movie catalog of Rotten Potatoes (Movie, Rating and
MovieCatalog from L2). There is no web page yet: the behaviour is checked through the domain classes.

## Constraints
Only the five ratings G, PG, PG-13, R, and NC-17 are used. No login, no age profiles, and no personal data collected.
Plain Java this week, no database.

## Open questions
What should show up if there are no movies with the rating the parent picked?
Should parents be able to pick more than one rating at the same time?
