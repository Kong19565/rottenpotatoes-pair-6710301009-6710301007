Tool: Gemini 4 Neon (Medium)
Date: 2026-12-08
Prompt: docs/ai/l4-prompt.txt

## 1. Test cases

| id | method | input | expected result | covers |
|---|---|---|---|---|
| TC-01 | requiresRating | 1950-06-15 | false | RP1, typical before-start date |
| TC-02 | requiresRating | 1968-10-31 | false | BV: one day before MPAA_START |
| TC-03 | requiresRating | 1968-11-01 | true | BV: exactly on MPAA_START |
| TC-04 | requiresRating | 1968-11-02 | true | BV: one day after MPAA_START |
| TC-05 | requiresRating | 1994-09-10 | true | RP2, typical on/after-start date |
| TC-06 | requiresRating | LocalDate.MIN | false | RP1, extreme minimum LocalDate |
| TC-07 | requiresRating | LocalDate.MAX | true | RP2, extreme maximum LocalDate |
| TC-08 | requiresRating | null | NullPointerException | RP3, invalid null date |
| TC-09 | isAllowed | 1950-06-15, null | true | DP1 x RT1, before start without rating |
| TC-10 | isAllowed | 1950-06-15, G | true | DP1 x RT2, before start with rating |
| TC-11 | isAllowed | 1968-10-31, null | true | BV before MPAA_START x RT1 |
| TC-12 | isAllowed | 1968-10-31, PG | true | BV before MPAA_START x RT2 |
| TC-13 | isAllowed | 1968-11-01, null | false | BV on MPAA_START x RT1 |
| TC-14 | isAllowed | 1968-11-01, G | true | BV on MPAA_START x RT2 (G) |
| TC-15 | isAllowed | 1968-11-01, R | true | BV on MPAA_START x RT2 (R) |
| TC-16 | isAllowed | 1968-11-01, NC-17 | true | BV on MPAA_START x RT2 (NC-17) |
| TC-17 | isAllowed | 1994-09-10, null | false | DP2 x RT1, on/after start without rating |
| TC-18 | isAllowed | 1994-09-10, PG-13 | true | DP2 x RT2, on/after start with rating |
| TC-19 | isAllowed | LocalDate.MAX, null | false | DP2 x RT1, extreme maximum LocalDate |
| TC-20 | isAllowed | null, null | NullPointerException | DP3, invalid null date |
| TC-21 | isAllowed | null, G | NullPointerException | DP3 with non-null rating |

## 2. Partitions and boundary values

**requiresRating(releaseDate)**
- Partitions:
  - RP1: releaseDate before 1968-11-01 -> false
  - RP2: releaseDate on or after 1968-11-01 -> true
  - RP3: null -> NullPointerException
- Boundary values: 1968-10-31 (just below), 1968-11-01 (on), 1968-11-02 (just above).
- Extra extremes: LocalDate.MIN and LocalDate.MAX.

**isAllowed(releaseDate, rating)**
- Date partitions:
  - DP1: before 1968-11-01
  - DP2: on or after 1968-11-01
  - DP3: null -> NullPointerException
- Rating partitions:
  - RT1: null (no rating)
  - RT2: non-null (G, PG, PG-13, R, NC-17)
- Expected results by combination: DP1 x RT1 -> true, DP1 x RT2 -> true, DP2 x RT1 -> false, DP2 x RT2 -> true.
- Boundary values: 1968-10-31, 1968-11-01, 1968-11-02 crossed with RT1 and RT2.

## 3. Undecided cases and assumptions

**Cases the contract does not decide**
1. Whether a movie released before 1930 (e.g., 1900-01-01) is valid in the wider system; the Javadoc states that rule belongs to `Movie`.
2. Whether future release dates (e.g., 2099-01-01) are accepted or restricted; the contract defines no upper date bound.
3. Whether `ReleasePolicy` is thread-safe under concurrent calls, beyond stating that the methods are pure functions with no state.
4. Whether the class constructor is private or cannot be instantiated.

**Assumptions not stated in the contract**
1. The Javadoc wording is the complete oracle for expected results and exceptions.
2. `Rating` contains only the five enum constants `G`, `PG`, `PG-13`, `R`, `NC-17`, and every non-null `Rating` satisfies the policy regardless of release year.
3. Dates follow the ISO calendar (`java.time.LocalDate`) with no time-zone conversion.
4. Methods are pure and side-effect free, so calls can be tested independently in any order.
