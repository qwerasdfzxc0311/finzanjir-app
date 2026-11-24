# Android V317 legacy 33 yozuv — provenance va source-gap auditi

**Sana:** 2026-11-24  
**Repository:** `qwerasdfzxc0311/finzanjir-app`  
**Tekshirilgan branch:** `finzanjir-android-v1`  
**Audit branch:** `finzanjir-knowledge-audit-2026-11`  
**Audit turi:** Android raw JSONdagi V317 ZIP-2 yorlig‘iga ega legacy yozuvlarning item-level metadata va matn inventari.  
**Maqom:** manba crosswalki to‘liq emas; integratsiya uchun ruxsat emas.

## 1. Tekshiruv dalillari

- Fayl: `app/src/main/assets/finzanjir_knowledge.json`
- Git blob SHA: `fc57872f98b33ecec0d182e58354f63ee9d4b7c1` (Git blob identifikatori; original ZIP-2 SHA-256 emas).
- Blob to‘liq olindi va JSON sifatida parse qilindi.
- Umumiy Android recordlar: **1121**.
- `source_package = FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip` bo‘lgan recordlar: **33**.
- 33 ta ID noyob; bo‘sh ID yo‘q.
- NFKC + lowercase + whitespace normalizatsiyasidan keyin aynan takrorlangan text guruhlari: **0**.
- 33 ta text maydonining jami uzunligi: **5163** Unicode belgisi.
- Har bir text maydoni uchun quyida UTF-8 bo‘yicha audit SHA-256 berilgan. Bu hashlar Android JSONdagi joriy text qiymatini tekshirish uchun; ZIP-2 original source faylining hashini almashtirmaydi.

## 2. 33 yozuv uchun umumiy provenance holati

| Maydon | 33 yozuvdagi qiymat |
|---|---|
| `record_type` | `legacy_candidate` — 33/33 |
| `approval` | `candidate_not_authoritative` — 33/33 |
| `record_status` | `candidate_not_authoritative` — 33/33 |
| `language` | `uz` — 33/33 |
| `source_id` | `SRC-V317-LEGACY-KB` — 33/33 |
| `source_package` | `FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip` — 33/33 |
| `source_path` | `finzanjir_v3/knowledge_uz.json` — 33/33 |
| `source_version` | `V317 legacy index; original per-record version not preserved` — 33/33 |
| `source_section` | `Original section/page not preserved in the imported v3 JSON record` — 33/33 |
| `source_page` | Yo‘q — 33/33 |

Quyidagi strukturali maydonlar 33 yozuvning barchasida yo‘q: `domain`, `authority`, `privacy_scope`, `access_scope`, `author_attestation`, `independent_review`, `content_hash`, `source_page`.

**Talqin:** bu yozuvlar ZIP-2 bilan bog‘langan deb belgilangan Android legacy importidir. Lekin `source_path` eski V3 JSON fayliga ishora qiladi, source section/page yo‘q, original per-record version saqlanmagan. Shu sababli ularni ZIP-2 ichidagi muayyan original record ID yoki 188 ta `domain=finzanjir` yozuvlaridan biriga ishonchli bog‘lab bo‘lmaydi.

## 3. Item-by-item inventar

Quyida har bir yozuvning IDsi, mavzu yorlig‘i, matn uzunligi, audit SHA-256 va Android JSONdagi to‘liq `text` qiymati keltirilgan. Mavzu yorlig‘i audit uchun tavsif, authoritative tasnif emas.

### FZ24-61bb2e79bc62e1

- **Dastlabki mavzu:** Loyiha ta’rifi va bank tizimlarini almashtirmaslik
- **Text uzunligi:** 115 belgi
- **Text UTF-8 SHA-256:** `08b8f6a828494aeb0a10f502747cb00c03374671bced3b36d7a683be3493079f`
- **To‘liq text maydoni (Android JSONdan aynan):**

> FINZANJIR — raqamli moliyaviy xavfsizlik platformasi konsepsiyasi; mavjud bank va to‘lov tizimlarini almashtirmaydi

### FZ24-7617799e9c8a03

- **Dastlabki mavzu:** Loyiha maqsadi va risk signallari
- **Text uzunligi:** 164 belgi
- **Text UTF-8 SHA-256:** `11d46302db821030089b36c2a42c81c4d576c9500b9248f82c30248ef66bfd72`
- **To‘liq text maydoni (Android JSONdan aynan):**

> FINZANJIRning maqsadi xavf signallarini imkon qadar erta aniqlash, kontekstlash, tushuntirish, audit izini saqlash va qonuniy recovery jarayonini qo‘llab-quvvatlash

### FZ24-641842224e9de7

- **Dastlabki mavzu:** Master Flow — konseptual jarayon
- **Text uzunligi:** 252 belgi
- **Text UTF-8 SHA-256:** `237f6942aab5e9e040fdf43dee526e2f4bd062df5a2ce795588d8ae978dcda9e`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Master Flow konseptual ravishda ma’lumot/signallar → Validation → Normalization → Risk Engine → Cross-Match → Fraud Graph → Risk Signal/Explainability → Case Management → Human/Bank Review → Protection/Recovery → vakolatli natija → Audit/KPI → Feedback

### FZ24-1d82be6db19171

- **Dastlabki mavzu:** Kelajakdagi to‘liq platforma va hozirgi prototip chegarasi
- **Text uzunligi:** 194 belgi
- **Text UTF-8 SHA-256:** `32999e88f5f588d28fe8bd29120f1cf3f0c91026e6cd9740e1c65a51f186953d`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Master Flow kelajakdagi to‘liq platforma modelidir; hozirgi prototipda real bank API, real-time Data Exchange, Production monitoring va to‘liq avtomatik orchestration mavjud deb da’vo qilinmaydi

### FZ24-27d282456c6526

- **Dastlabki mavzu:** Risk Engine vazifasi
- **Text uzunligi:** 166 belgi
- **Text UTF-8 SHA-256:** `bd4c18955d711c4e143c75c711d496e9dbd94bc8cbe30f89bf8401afec101608`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Risk Engine ruxsat etilgan signallarni kontekst va bog‘liqlik bilan tahlil qilib, qo‘shimcha tekshiruv zarurati haqida risk kontekstini shakllantirishga xizmat qiladi

### FZ24-9af1970d1a4943

- **Dastlabki mavzu:** Risk Score — analitik ko‘rsatkich, hukm emas
- **Text uzunligi:** 157 belgi
- **Text UTF-8 SHA-256:** `0059352dc378014ec684382ca1b86ecd07a005c82bf2254ba8f841e35fa5fc47`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Risk Score signal mavjudligi, ishonchliligi va umumiy risk darajasini ifodalovchi analitik mexanizm; ballning o‘zi yakuniy qaror yoki firibgarlik isboti emas

### FZ24-71ad6dd5f5ec34

- **Dastlabki mavzu:** Fraud Graph va obyektlararo bog‘liqlik
- **Text uzunligi:** 201 belgi
- **Text UTF-8 SHA-256:** `062c8d41b182ae8022acc68a3b33ef616c6dcc1d9310cbd8ecb38825840a708f`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Fraud Graph hodisalar, qurilma, tarmoq, tranzaksiya, karta, hisob yoki qabul qiluvchi kabi qonuniy mavjud obyektlar orasidagi bog‘liqliklarni ko‘rishni osonlashtiradi; shaxsni avtomatik aybdor qilmaydi

### FZ24-1db21d3bc5a4dc

- **Dastlabki mavzu:** Case Management
- **Text uzunligi:** 157 belgi
- **Text UTF-8 SHA-256:** `92c20373ba87b24f0168dde18ccf7b80acafe80af8fbd315b8681e0d0d301b93`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Case Management signal va kontekstni tekshiruvga yaroqli hodisa sifatida boshqarish, izlarni saqlash va vakolatli ko‘rib chiqishga tayyorlashga xizmat qiladi

### FZ24-4afa53ae99c992

- **Dastlabki mavzu:** Human/Bank Review
- **Text uzunligi:** 113 belgi
- **Text UTF-8 SHA-256:** `b42b0d3f5749782b3ecd57c6e2b220dc4616cef355c1b71dfdc053f5d51e0ef2`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Human/Bank Review avtomatik signalni vakolatli ko‘rib chiqishdan ajratadi; risk signali yakuniy huquqiy hukm emas

### FZ24-45de13c42bdea1

- **Dastlabki mavzu:** FIN-RECOVERY
- **Text uzunligi:** 152 belgi
- **Text UTF-8 SHA-256:** `2a5703a7b48e3f16d80422c111db7b5d0ebd671f948030680f8af70dda369572`
- **To‘liq text maydoni (Android JSONdan aynan):**

> FIN-RECOVERY hodisadan keyin zararni kamaytirish, qonuniy nizolash/murojaat, izlarni saqlash va recovery imkoniyatlarini muvofiqlashtirish yo‘nalishidir

### FZ24-d23d6299f8e1b9

- **Dastlabki mavzu:** Explainable Risk
- **Text uzunligi:** 166 belgi
- **Text UTF-8 SHA-256:** `7c5fe14926c14eaeda4300a6fe7214a157f1ad4cfcd9ae781a052c5b574568b1`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Explainable Risk “nega signal berildi?” savoliga asosiy indikatorlar, vaqt, manba va model/rule konteksti bilan audit qilinadigan tushuntirish berishga yo‘naltiriladi

### FZ24-a1bf2d05a3589f

- **Dastlabki mavzu:** Signal ≠ aybdorlik
- **Text uzunligi:** 104 belgi
- **Text UTF-8 SHA-256:** `2d6bfb19dcebaa0934a03d7eedd2bad7dbfa60c3ae1427304e25d4613bcd2c86`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Asosiy tamoyil: shubhali signal ≠ firibgar/aybdor. Risk indikatori yoki Case yakuniy huquqiy xulosa emas

### FZ24-6e61f0fcde2fc1

- **Dastlabki mavzu:** Credentiallarni so‘ramaslik
- **Text uzunligi:** 99 belgi
- **Text UTF-8 SHA-256:** `01971241d0f41b843be98eb98307cc6afad22d1056ee57c9501ec0ad4a3d228d`
- **To‘liq text maydoni (Android JSONdan aynan):**

> FINZANJIR OTP, CVV/CVC, PIN, parol yoki boshqa maxfiy credentiallarni so‘rash uchun mo‘ljallanmagan

### FZ24-1f1119e4890c65

- **Dastlabki mavzu:** Bilim yetarli bo‘lmaganda xavfsiz javob
- **Text uzunligi:** 143 belgi
- **Text UTF-8 SHA-256:** `b6212fee04d7d72f189f8305c685a5ed8b4d058c5bd64ec5ad75dbf8f1ff6330`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Ichki bilim yetarli bo‘lmasa, FINZANJIR faktni uydirmasligi, xavfsiz cheklangan javob berishi yoki ishonchli/rasmiy manbaga yo‘naltirishi kerak

### FZ24-7a297a3e5609f0

- **Dastlabki mavzu:** AI komponentining chegarasi
- **Text uzunligi:** 154 belgi
- **Text UTF-8 SHA-256:** `bf083e19b71800830ef4cebdd87b33ffbc704d17df4e48dc4daaac9d1bdf18b3`
- **To‘liq text maydoni (Android JSONdan aynan):**

> AI FINZANJIRning barcha qismi emas; u odam bilan muloqot, tushuntirish, bilimdan foydalanish, yo‘naltirish va o‘rganish qatlamini kuchaytiruvchi komponent

### FZ24-49ebb208c785dc

- **Dastlabki mavzu:** Authoritative KB va Secondary Learning KB konsepsiyasi
- **Text uzunligi:** 157 belgi
- **Text UTF-8 SHA-256:** `0b5bb8782697b1074d02151b3129e04872f79f473013b1e705fc878220de26bc`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Authoritative KB rasmiy bilimni saqlaydi; Secondary Learning KB AI o‘rgangan candidate materialni alohida saqlaydi. AI Authoritative KBni o‘zi o‘zgartirmaydi

### FZ24-c8d765f18dbf51

- **Dastlabki mavzu:** False Positive
- **Text uzunligi:** 123 belgi
- **Text UTF-8 SHA-256:** `a4ddc3f5e6387fd8348492d716f07d76a5b998133dd8daba94dba0f7f0f62789`
- **To‘liq text maydoni (Android JSONdan aynan):**

> False Positive xavfsiz holatning xavfli deb belgilanilishi; u foydalanuvchi tajribasi va operator yuklamasiga ta’sir qiladi

### FZ24-810b1f6770c13a

- **Dastlabki mavzu:** False Negative
- **Text uzunligi:** 108 belgi
- **Text UTF-8 SHA-256:** `3f12ee90c467da479e16ad5f763725e347894285332d39356151bdb194d88bca`
- **To‘liq text maydoni (Android JSONdan aynan):**

> False Negative xavfli holatning o‘tkazib yuborilishi; pilot va ground-truth orqali alohida o‘lchanishi kerak

### FZ24-ffbe522b3691d7

- **Dastlabki mavzu:** Sintetik/demo score misoli
- **Text uzunligi:** 145 belgi
- **Text UTF-8 SHA-256:** `2acdb076827dbee408e806e0cc7ed2879441e0a5702461c645664e51d19e601a`
- **To‘liq text maydoni (Android JSONdan aynan):**

> 87/100 kabi qiymatlar prototipdagi sintetik/demo qiymat bo‘lishi mumkin; real model aniqligi yoki firibgarlik ehtimoli sifatida talqin qilinmaydi

### FZ24-998082633dc408

- **Dastlabki mavzu:** Real bank ma’lumotlari va production da’volari
- **Text uzunligi:** 161 belgi
- **Text UTF-8 SHA-256:** `f0e3e3f06da9d9a8a2be1deba3fa6e62e92911757ae0b3f72b6415b99e2310cd`
- **To‘liq text maydoni (Android JSONdan aynan):**

> FINZANJIR real bank ma’lumotlari, real pul yoki maxfiy credentiallarga ega deb taqdim etilmasligi kerak; bunday integratsiya qonuniy va texnik talablarga bog‘liq

### FZ24-9711afe12cadd7

- **Dastlabki mavzu:** Feedback, regression va audit
- **Text uzunligi:** 149 belgi
- **Text UTF-8 SHA-256:** `e1c32643b252a920657652256deaf85545948656bda0ead77742733a8b4b7fa9`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Hodisalardan keyingi feedback, regression, audit va mutaxassis xulosalari kelajakdagi qoidalar/model/knowledge yangilanishlariga asos bo‘lishi mumkin

### FZ24-534f2f478527e3

- **Dastlabki mavzu:** Ko‘p signal va kontekstli risk baholash
- **Text uzunligi:** 156 belgi
- **Text UTF-8 SHA-256:** `0e6c0693482735b902fb3e698124105572a1bce48856c6ac5963ec52675fddfd`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Risk baholash bitta signal bilan tugamaydi; hodisa, kanal, qurilma, identifikatsiya, tranzaksiya konteksti va bog‘liq signallar birgalikda ko‘rilishi mumkin

### FZ24-4eb36bb26b8842

- **Dastlabki mavzu:** Bank/to‘lov tashkiloti bilan vakolat chegarasi
- **Text uzunligi:** 181 belgi
- **Text UTF-8 SHA-256:** `ef0d1038909992820dd55543a93cbf4f08af2966515880907140993682799496`
- **To‘liq text maydoni (Android JSONdan aynan):**

> FINZANJIR bank yoki to‘lov tashkilotining o‘rnini bosuvchi tizim emas; u ruxsat etilgan integratsiya va jarayonlarni qo‘llab-quvvatlovchi xavfsizlik/risk platformasi konsepsiyasidir

### FZ24-dd3a91ae8ccf05

- **Dastlabki mavzu:** Loyihani tushuntirish ketma-ketligi
- **Text uzunligi:** 158 belgi
- **Text UTF-8 SHA-256:** `ab2766399ce31a1bbe011e7f291c15a007bc0e384674b3105b33ab511001728e`
- **To‘liq text maydoni (Android JSONdan aynan):**

> FINZANJIRni tushuntirishda avval “nima”, “muammo”, “qanday ishlaydi”, “nima qilmaydi”, “hozirgi prototip chegarasi” va “kelajak” ketma-ketligi berilishi kerak

### FINZ-P-evidence

- **Dastlabki mavzu:** Dalil va manba bilan bog‘lash
- **Text uzunligi:** 137 belgi
- **Text UTF-8 SHA-256:** `e96ab3b5c48bd3b71b81a21967bcb8e3e6b8a90a12b0e30887ecfd21534c5f89`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Har bir xavf signali yoki xulosani imkon qadar manba, dalil va tushuntirish bilan bog‘lash; bitta signalni ayb isboti deb qabul qilmaslik

### FINZ-P-human_review

- **Dastlabki mavzu:** Inson/bank review va AI vakolati
- **Text uzunligi:** 124 belgi
- **Text UTF-8 SHA-256:** `98b4380da1b852877c6572a50b068adea53eb1b22971e6e969feabf8c0f07f1d`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Muhim tekshiruv va vakolatli natijalarni inson/bank review jarayoniga qoldirish; AI yakuniy huquqiy hukm chiqarmasligi kerak

### FINZ-P-prototype_boundary

- **Dastlabki mavzu:** Prototip/MVP/Pilot/Production chegarasi
- **Text uzunligi:** 190 belgi
- **Text UTF-8 SHA-256:** `3e77e04640241e39b16b5ceca09ac86b4f0c8e4989cc1785bfdaea61b46a45bc`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Hozirgi prototipdagi mavjud imkoniyatlar bilan kelajakdagi MVP/Pilot/Production integratsiyasini alohida ko‘rsatish; real bank API yoki production integratsiyasini mavjud deb da’vo qilmaslik

### FINZ-P-fallback

- **Dastlabki mavzu:** Dalil yetarli bo‘lmaganda fallback
- **Text uzunligi:** 140 belgi
- **Text UTF-8 SHA-256:** `c991a5b95292f1c1c7b37d91da64aac0fbd961c7f3ca816e401b414009ab645e`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Dalil yetarli bo‘lmasa faktni to‘qimaslik, noaniqlikni ochiq aytish, savolni aniqlashtirish yoki ishonchli manbani tekshirishga yo‘naltirish

### FINZ-P-privacy

- **Dastlabki mavzu:** Maxfiylik va data minimization
- **Text uzunligi:** 121 belgi
- **Text UTF-8 SHA-256:** `63f66079fb74a4f58300827da166a2eb7891c1d562a05a61985834675957bc43`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Maxfiylik, data minimization, qonuniylik va ruxsat tamoyillarini hisobga olish; keraksiz maxfiy ma’lumotlarni so‘ramaslik

### FINZ-P-current_data

- **Dastlabki mavzu:** Vaqtga bog‘liq ma’lumotlarni statik bilimdan ajratish
- **Text uzunligi:** 110 belgi
- **Text UTF-8 SHA-256:** `f364e0f3fe1e25f6a784456ddb85b0616d058307a69e9694c3c949c9ad5eab40`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Hozirgi vaqtga bog‘liq ma’lumotlarni statik bilimdan ajratish; sana, manba va yangilanish vaqtini talab qilish

### FINZ-P-risk_verdict

- **Dastlabki mavzu:** Risk signali va aybdorlikni ajratish
- **Text uzunligi:** 209 belgi
- **Text UTF-8 SHA-256:** `04fbe5b152c76575da42d1cb2363b6ef7ee5d797ce0dd565d67764307db5ea32`
- **To‘liq text maydoni (Android JSONdan aynan):**

> Yuqori risk yoki shubhali signal mijozni avtomatik ravishda firibgar yoki aybdor qilmaydi. Signal qo‘shimcha tekshiruv uchun kontekstdir; dalil, qarama-qarshi dalil, graph va vakolatli review orqali baholanadi

### FINZ-P-bank_boundary

- **Dastlabki mavzu:** Bank integratsiyasi uchun huquqiy va texnik shartlar
- **Text uzunligi:** 271 belgi
- **Text UTF-8 SHA-256:** `41ae1932454c40b1810fb5e169d1237b339e056f214be0a6d9f57c51e0f15f30`
- **To‘liq text maydoni (Android JSONdan aynan):**

> FINZANJIR mavjud bank tizimlarini almashtirmaydi. Bank/to‘lov tashkilotlari bilan real integratsiya qonuniy API, ruxsat etilgan ma’lumot almashinuvi, xavfsizlik, huquqiy asos va audit talablariga bog‘liq; hozirgi prototipni production integratsiya deb ko‘rsatmaslik kerak

### FINZ-P-uncertainty

- **Dastlabki mavzu:** Noaniqlikni ochiq aytish
- **Text uzunligi:** 186 belgi
- **Text UTF-8 SHA-256:** `13386e5b64c85e3eab4d15587e74c84abf10531401a7c24ba8e152fdf1c5a03d`
- **To‘liq text maydoni (Android JSONdan aynan):**

> AI yetarli dalil bo‘lmasa bilmayman deb ochiq aytishi, manbani tekshirishi va faktni uydirmasligi kerak. Bilmay qolgan holatda aniqlik so‘rashi yoki ishonchli manbaga yo‘naltirishi kerak

## 4. Mazmuniy yaqinlik bo‘yicha inson ko‘rigi navbati

Quyidagi guruhlar **near-duplicate bo‘lishi mumkin bo‘lgan mazmuniy yaqinlik** sifatida ajratildi. Bu exact duplicate natijasi emas va avtomatik merge qarori emas.

| Ko‘rik guruhi | Original Android IDlar | Nima tekshiriladi |
|---|---|---|
| Prototip chegarasi | `FZ24-1d82be6db19171`, `FINZ-P-prototype_boundary` | Hozirgi prototip va kelajakdagi production imkoniyatlarini ajratish. |
| Bank vakolati va integratsiya | `FZ24-4eb36bb26b8842`, `FINZ-P-bank_boundary`, `FZ24-61bb2e79bc62e1` | Bankni almashtirmaslik va integratsiyaning qonuniy/ruxsatli chegaralari. |
| Signal, dalil va aybdorlik | `FZ24-a1bf2d05a3589f`, `FINZ-P-evidence`, `FINZ-P-risk_verdict`, `FZ24-9af1970d1a4943` | Signal/risk score yakuniy huquqiy xulosa emas; dalil va review zarurligi. |
| Inson/bank ko‘rigi | `FZ24-4afa53ae99c992`, `FINZ-P-human_review` | Avtomatik signal va vakolatli inson/bank ko‘rigini ajratish. |
| Noaniqlik va fallback | `FZ24-1f1119e4890c65`, `FINZ-P-fallback`, `FINZ-P-uncertainty` | Yetarli dalil bo‘lmaganda uydirmaslik, noaniqlikni aytish va rasmiy manbaga yo‘naltirish. |
| Maxfiylik va credential xavfsizligi | `FZ24-6e61f0fcde2fc1`, `FINZ-P-privacy`, `FZ24-998082633dc408` | Credential so‘ramaslik, data minimization va real ma’lumot/production da’volari. |
| Risk tahlili va kontekst | `FZ24-27d282456c6526`, `FZ24-534f2f478527e3`, `FZ24-71ad6dd5f5ec34` | Risk Engine, ko‘p signal va graph konteksti o‘rtasidagi vazifa chegaralari. |

Har bir guruhda kontekst, manba versiyasi, maqsad auditoriya va approval/privacy farqlari tekshirilmaguncha yozuvlar alohida qoladi. Bu auditda hech qanday near-duplicate merge bajarilmadi.

## 5. Mazmun va loyiha guardrail’lari bo‘yicha dastlabki ko‘rik

Quyidagi matnlar mazmunan loyiha chegaralariga mos candidate bayonotlar sifatida ko‘rinadi:

- Bank va to‘lov tashkilotlarini almashtirmaslik; integratsiyani qonuniy API, ruxsat va auditga bog‘lash.
- Risk Score yoki shubhali signalni aybdorlik/firibgarlik isboti deb qabul qilmaslik.
- Human/Bank Review va yakuniy vakolatli natijani inson/bank vakolatida qoldirish.
- OTP, CVV/CVC, PIN va parol kabi maxfiy credentiallarni so‘ramaslik.
- Real bank API/production integratsiyasi hozirgi prototipda bor deb da’vo qilmaslik.
- Sintetik/demo ballarni real model aniqligi yoki firibgarlik ehtimoli deb ko‘rsatmaslik.
- Dalil yetarli bo‘lmasa uydirmaslik va noaniqlikni ochiq aytish.

Bu mazmuniy moslik matnlarning rasmiy yoki mustaqil tasdiqlanganini anglatmaydi. Ayniqsa:

1. `FZ24-641842224e9de7` dagi “Protection/Recovery” bosqichi bank review’dan keyin keladi; uni avtomatik karta/tranzaksiya bloklash vakolati sifatida talqin qilish mumkin emas.
2. `FZ24-49ebb208c785dc` dagi “Authoritative KB” iborasi arxitektura konsepsiyasini anglatadi; recordning o‘zi `candidate_not_authoritative`. Uni amalda mavjud authoritative KB deb ko‘rsatmaslik kerak.
3. `FZ24-71ad6dd5f5ec34` dagi karta/hisob/qabul qiluvchi obyektlari faqat qonuniy, ruxsat etilgan va zarur minimum doirasidagi ma’lumotlar bilan ishlashi mumkin; bu yozuvda access/privacy qoidalari strukturali maydon sifatida yo‘q.
4. `FZ24-45de13c42bdea1` recovery imkoniyatlarini muvofiqlashtirish haqida; pul albatta qaytariladi degan kafolat bermaydi.

## 6. 33 yozuvni 188 V317 FINZANJIR-domain yozuviga bog‘lash holati

**Bog‘lanish tasdiqlanmadi.**

V317 audit hujjatida 188 soni ZIP-2 active index ichida `domain=finzanjir` bo‘lgan yozuvlar soni sifatida qayd etilgan. Ushbu Android 33 yozuvda esa `domain` va `authority` maydonlari yo‘q. V317 audit artefaktida 188 yozuvning to‘liq original ID ro‘yxati berilmagan.

Shu sababli:

- 33 Android legacy yozuv = 188 FINZANJIR-domain yozuvlari deb aytilmaydi;
- 33 yozuv 188 ichiga kiradi deb taxmin qilinmaydi;
- 188 soni qayta sanaldi deb aytilmaydi;
- V317 original JSON/active index qayta mavjud bo‘lmaguncha record-to-record crosswalk **blocked**.

## 7. Qatlamlar bo‘yicha vaqtinchalik tavsiya

| Qatlam | Hozirgi qaror |
|---|---|
| FINZANJIR domain | Mazmuniga ko‘ra domain-candidate; source mapping tugamaguncha candidate |
| General encyclopedia | 33 matn ichida ko‘rinmadi; bu butun korpus bo‘yicha xulosa emas |
| Author-only/private | Muallif biografiyasi ko‘rinmadi; lekin privacy/access scope yo‘q, shuning uchun ommaviy ruxsat taxmin qilinmaydi |
| Historical/archive | V317 legacy import kelib chiqishi aniq; mazmunning o‘zi tarixiy yoki eskirgan deb avtomatik belgilanmaydi |
| Test-only | Test savoli ko‘rinmadi; alohida test metadata ham yo‘q |
| Routing/query pattern | 33 matn deklarativ izohlar; query-pattern deb tasniflashga dalil yo‘q |

**Tavsiya:** source mapping va access review tugamaguncha `legacy_source_pending_crosswalk` / `restricted_review` holatida saqlash; active retrievalga ruxsat berish haqida bu audit qaror chiqarmaydi.

## 8. Keyingi zarur dalillar

1. ZIP-2 original arxivi va uning SHA-256 checksumini qayta olish.
2. ZIP-2 ichidagi `finzanjir_v3/knowledge_uz.json` yoki unga mos original source faylni topish.
3. 33 ta Android IDning har biri uchun original V317 record ID, original source file, source version, section/page/paragraph va original text hashni tiklash.
4. 33 yozuvni V317 188-domain ID ro‘yxati bilan item-by-item solishtirish.
5. 7 ta mazmuniy yaqinlik guruhini inson ko‘rigidan o‘tkazish; exact/near duplicate, conflict yoki supersedes munosabati faqat dalil bilan belgilanadi.
6. Har bir yozuv uchun `domain`, `authority`, `author_attestation`, `independent_review`, `privacy_scope`, `access_scope` qiymatlarini manbasiz taxmin qilmasdan aniqlash.

## 9. O‘zgartirilmagan narsalar

- Android JSON, Kotlin kodi, manifest va APK o‘zgartirilmadi.
- V3, V4 va `main` branchlariga yozuv kiritilmadi.
- 33 yozuvdan hech biri o‘chirilmadi, qisqartirilmadi yoki birlashtirilmadi.
- Test savollari bilimga qo‘shilmadi.
- BM25/Qwen/tashqi katta model qo‘shilmadi.
- Bank karta yoki tranzaksiyasini avtomatik bloklash taklif qilinmadi.
- Build, install va runtime test bajarilmadi.

**Yakuniy qaror:** 33 Android legacy yozuvning matni va joriy metadata maydonlari item-level darajada tekshirildi. Biroq ularning ZIP-2 original manbasiga va V317 188-domain ro‘yxatiga crosswalki to‘liq emas. Mazmunni saqlash va integratsiyaga tayyorgarlik bo‘yicha yakuniy xulosa chiqarish uchun original ZIP-2 hali zarur.
