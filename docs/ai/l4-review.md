# Review of docs/ai/l4-testcases.md
Reviewers: Kong19565 and Pongkarm. Checked against the contract in ReleasePolicy.java, its partitions and boundary values (worksheet 2.1).

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด เพิ่ม หรือเก็บ |
|---|---|---|
| 9: `TC-01 \| requiresRating \| 1950-06-15 \| false` | ไม่มีปัญหา เป็นตัวแทนค่ากลางของ RP1 (ก่อนวันขอบ) | เก็บ |
| 10: `TC-02 \| requiresRating \| 1968-10-31 \| false` | ไม่มีปัญหา เป็นค่าขอบล่างก่อน `MPAA_START` หนึ่งวัน | เก็บ |
| 11: `TC-03 \| requiresRating \| 1968-11-01 \| true` | ไม่มีปัญหา เป็นค่าขอบตรงวัน `MPAA_START` | เก็บ |
| 12: `TC-04 \| requiresRating \| 1968-11-02 \| true` | ซ้ำใน partition RP2 (`1968-11-01` เป็นค่าขอบและ `1994-09-10` เป็นค่ากลางแล้ว) | ตัด |
| 13: `TC-05 \| requiresRating \| 1994-09-10 \| true` | ไม่มีปัญหา เป็นตัวแทนค่ากลางของ RP2 (หลังวันขอบ) | เก็บ |
| 14: `TC-06 \| requiresRating \| LocalDate.MIN \| false` | เป็นค่าสุดขั้วของชนิดข้อมูล `LocalDate` ไม่ใช่ค่าขอบของ contract และซ้ำใน RP1 กับ TC-01 | ตัด |
| 15: `TC-07 \| requiresRating \| LocalDate.MAX \| true` | เป็นค่าสุดขั้วของชนิดข้อมูล `LocalDate` ไม่ใช่ค่าขอบของ contract และซ้ำใน RP2 กับ TC-05 | ตัด |
| 16: `TC-08 \| requiresRating \| null \| NullPointerException` | ไม่มีปัญหา ตรงกับ `@throws` สำหรับ RP3 | เก็บ |
| 17: `TC-09 \| isAllowed \| 1950-06-15, null \| true` | ไม่มีปัญหา เป็นตัวแทน `DP1 x RT1` ก่อนวันขอบไม่มี rating | เก็บ |
| 18: `TC-10 \| isAllowed \| 1950-06-15, G \| true` | ไม่มีปัญหา เป็นตัวแทน `DP1 x RT2` ก่อนวันขอบมี rating | เก็บ |
| 19: `TC-11 \| isAllowed \| 1968-10-31, null \| true` | ไม่มีปัญหา เป็นค่าขอบก่อนวันเริ่ม x ไม่มี rating | เก็บ |
| 20: `TC-12 \| isAllowed \| 1968-10-31, PG \| true` | ไม่มีปัญหา เป็นค่าขอบก่อนวันเริ่ม x มี rating | เก็บ |
| 21: `TC-13 \| isAllowed \| 1968-11-01, null \| false` | ไม่มีปัญหา ตรงกับ `@return` ของ `isAllowed` ที่สัญญาทั้ง true และ false | เก็บ |
| 22: `TC-14 \| isAllowed \| 1968-11-01, G \| true` | ไม่มีปัญหา เป็นค่าขอบตรงวันเริ่ม x ตัวแทน `RT2` | เก็บ |
| 23: `TC-15 \| isAllowed \| 1968-11-01, R \| true` | ซ้ำกับ TC-14 ใน partition `DP2 x RT2` เพราะ contract แยกแค่มีหรือไม่มี rating | ตัด |
| 24: `TC-16 \| isAllowed \| 1968-11-01, NC-17 \| true` | ซ้ำกับ TC-14 ใน partition `DP2 x RT2` เช่นเดียวกัน | ตัด |
| 25: `TC-17 \| isAllowed \| 1994-09-10, null \| false` | ไม่มีปัญหา เป็นตัวแทนค่ากลาง `DP2 x RT1` | เก็บ |
| 26: `TC-18 \| isAllowed \| 1994-09-10, PG-13 \| true` | ไม่มีปัญหา เป็นตัวแทนค่ากลาง `DP2 x RT2` | เก็บ |
| 27: `TC-19 \| isAllowed \| LocalDate.MAX, null \| false` | เป็นค่าสุดขั้วของชนิดข้อมูล ไม่ใช่ค่าขอบของ contract และซ้ำกับ TC-17 | ตัด |
| 28: `TC-20 \| isAllowed \| null, null \| NullPointerException` | ไม่มีปัญหา ตรงกับ `@throws` สำหรับ `DP3` | เก็บ |
| 29: `TC-21 \| isAllowed \| null, G \| NullPointerException` | ไม่มีปัญหา ช่วยยืนยันว่า `releaseDate` เป็น null ยังโยน NPE แม้มี rating | เก็บ |
| 38: `Boundary values: 1968-10-31 (just below), 1968-11-01 (on), 1968-11-02 (just above).` | `1968-11-02` ไม่ใช่ค่าขอบเพราะอยู่ partition RP2 เดียวกับ `1968-11-01` | แก้: ตัด `1968-11-02` เหลือค่าขอบสองวันคือ `1968-10-31` และ `1968-11-01` |
| 39: `Extra extremes: LocalDate.MIN and LocalDate.MAX.` | เป็นค่าสุดขั้วของชนิดข้อมูล Java ไม่ใช่ค่าขอบของ domain ใน contract | ตัด |
| 49: `Expected results by combination: DP1 x RT1 -> true, DP1 x RT2 -> true, DP2 x RT1 -> false, DP2 x RT2 -> true.` | ไม่มีปัญหา ตรงตาม `@return` ของ `isAllowed` ครบทั้งสี่ช่อง | เก็บ |
| 50: `Boundary values: 1968-10-31, 1968-11-01, 1968-11-02 crossed with RT1 and RT2.` | `1968-11-02` ไม่ใช่ค่าขอบระหว่าง partition | แก้: ตัด `1968-11-02` เหลือเฉพาะ `1968-10-31` และ `1968-11-01` ไขว้กับ RT1 และ RT2 |
| 55: `1. Whether a movie released before 1930 ... belongs to Movie.` | ไม่ใช่เรื่องที่ contract นี้ไม่ได้ตัดสิน แต่ Javadoc ระบุชัดเจนว่าเป็นหน้าที่ของ `Movie` | ตัด |
| 56: `2. Whether future release dates ... no upper date bound.` | ไม่มีปัญหา contract ไม่จำกัดวันอนาคตไว้จริง | เก็บ |
| 57: `3. Whether ReleasePolicy is thread-safe ...` | Javadoc ระบุว่าเป็น pure function ไม่มี state แล้ว และอยู่นอกขอบเขต black-box test | ตัด |
| 58: `4. Whether the class constructor is private ...` | เป็นรายละเอียดโครงสร้าง utility class ไม่ใช่พฤติกรรมของสอง method ตาม contract | ตัด |
| 61: `1. The Javadoc wording is the complete oracle ...` | ไม่มีปัญหา เป็นหลักการตั้ง oracle ของ black-box test | เก็บ |
| 62: `2. Rating contains only the five enum constants ...` | ไม่มีปัญหา สอดคล้องกับ contract และ `Rating` enum | เก็บ |
| 63: `3. Dates follow the ISO calendar (java.time.LocalDate) ...` | ไม่มีปัญหา ตรงกับชนิดพารามิเตอร์ `LocalDate` | เก็บ |
| 64: `4. Methods are pure and side-effect free ...` | ไม่มีปัญหา ตรงกับ Javadoc ของ class | เก็บ |

Kept: ร่างครอบคลุมค่าขอบ `1968-10-31` และ `1968-11-01` พร้อมตารางผลของ `isAllowed` ทั้งสี่ช่อง (`DP1 x RT1` ถึง `DP2 x RT2`) และกรณี `null` ทั้งคู่และ `null` เฉพาะวันที่ได้อย่างครบถ้วน
Counts: แก้ 2 ตัด 10 เพิ่ม 0 เก็บ 21
Contract changed: none
