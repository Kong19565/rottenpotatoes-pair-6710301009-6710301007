# Review of docs/ai/l3-draft.md
Reviewers: Kong19565 and Pongkarm. Checked against docs/intent/movie-filter.md and SMART.

| บรรทัดในร่าง | ปัญหา | ตัดสิน: แก้ ตัด หรือเก็บ |
|---|---|---|
| 18: "The filter operation shall accept exactly one rating per call." (REQ-5) | ลูกค้ายังไม่ตัดสินเรื่องเลือกหลาย rating พร้อมกัน (อยู่ใน Open questions) แต่ร่างฟันธงให้รับทีละค่า แถมคำว่า per call เป็นภาษาโค้ด | แก้: เอาไปถาม customer proxy ก่อนว่าจะให้เลือกทีละค่าหรือหลายค่า |
| 22: "shall return an empty list and shall not throw an exception" (REQ-9) | ร่างเดาคำตอบของ Open question ข้อ 1 แทนลูกค้า และ exception เป็นคำของโค้ดที่ผู้ใช้ไม่เห็น | แก้: ถาม customer proxy ตรงๆ ว่าถ้าไม่มีหนัง rating นั้นอยากให้เห็นอะไร |
| 23: "shall reject the call with an error that names the five allowed ratings" (REQ-10) | intent ไม่ได้พูดถึงการเลือกค่าที่ไม่มีอยู่จริง ลูกค้าไม่ได้ขอเรื่องนี้ | ตัด |
| 24: "The filter operation shall not modify the catalog." (REQ-11) | ลูกค้าไม่ได้ขอ และผู้ปกครองไม่เห็นการทำงานข้างในแบบนี้ | ตัด (ย้ายไปเขียนเป็น unit test แทน) |
| 41: "The selection takes one call and needs no login" (AC-1.5) | คำว่า one call วัดจากโค้ด ไม่ใช่สิ่งที่ผู้ใช้เห็น จึงไม่ผ่าน Measurable ส่วนเรื่องไม่ login เป็น constraint อยู่แล้ว | ตัด |
| 80: "### Story 3: Clear empty result" | ไม่ใช่ story ใหม่ที่ส่งมอบแยกได้ แต่เป็น sad path ของ Story 1 เวลาหาหนังไม่เจอ | แก้: ยุบไปเป็น sad path ของ Story 1 (บัตรใบที่ 3) |
| 110: "**Suitability is not the same as rating.**" | ข้อกังวลนี้ตรงประเด็น เพราะระบบกรองแค่ตาม rating ไม่ได้ดูเนื้อหาข้างใน | เก็บ |

Kept: ร่างติดป้ายกำกับไว้เองตรงจุดที่เดา เช่น *[Tie-break rule is an assumption]* และ *[Pending open question]* ในบรรทัด 21–22 ทำให้ไล่หาจุดที่ต้องกลับไปถาม customer proxy ได้เร็วขึ้น
Counts: แก้ 3 ตัด 3 เก็บ 1
Customer proxy: รอยืนยันบัตรทั้งสามใบในโจทย์ 3 (2026-11-25)
