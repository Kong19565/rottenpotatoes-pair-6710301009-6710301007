# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-12-09 | Kong19565 and Pongkarm | none (instructor sample draft) | findByRating draft and 2 tests | 4 tests from the Javadoc, 3 red on the draft; mutant caught; ./mvnw -B verify green | rejected 3 defects (null handling, sorting, mutable list) and null-accepting test; kept findByRatingReturnsMoviesWithThatRating |
| 2026-12-22 | Kong19565 and Pongkarm | Claude Code (Claude Sonnet 5.5) | MoviesController handlers index, newForm and create | 3 slice tests green on the draft; running app: GET /movies/1 was 404 and the rating list showed only -- choose --; our 2 tests for these were red on the draft and green after our fix | kept index, newForm and create; added show and ratings |
เอ่อ... วันที่ 22 ธันวาฯ 2026 ผม (โป่ง) ลองให้ Antigravity (Gemini) ช่วยทำแล็บ แล้วก็... เผลอแปะดราฟต์ lab-kit ของ Task 5 ลงไปก่อน แล้วค่อยรัน Spring Boot กับ curl เช็ก Task 6 และ 7c ต่อ จากนั้นก็ยัด slice tests ไป 2 ตัวใน MoviesControllerTest (7a) แถมทำ show/ratings ใน MoviesController (7b) แล้วก็ร่างโน้ตชีทส่งงานแบบงงๆ
ตอนตรวจงานก็รัน ./mvnw -B test ดูว่า 51 กับ 53 เปลี่ยนจากแดงเป็นเขียวจริงไหม ส่อง git diff src/main, git log trailers แล้วก็ผล curl/grep สดๆ พอนั่งทวนอีกทีก็เพิ่งรู้ว่าเลขบรรทัดตรง 5.3 ดันผิด เลยแก้ใหม่ สรุปคือโค้ดกับเทสต์ที่เช็กแล้วว่าผ่านก็เก็บไว้ตามเดิม ส่วนโน้ต 5.3 ก็แก้ตัวเลขให้ตรงกับความจริงครับ
