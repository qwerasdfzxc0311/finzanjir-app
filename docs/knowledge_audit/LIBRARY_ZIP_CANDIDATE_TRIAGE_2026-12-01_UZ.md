# FINZANJIR — Library ZIP nomzodlarini chuqur saralash (2026-12-01)

**Maqsad:** ZIP-1 va ZIP-2 asl arxivlari o‘rniga boshqa FINZANJIR ZIP faylini xato qabul qilish xavfini kamaytirish; Library'dagi nomzodlarning ichki tarkibi, checksum'i, nusxa takrorlari va metadata yetishmovchiligini qayd etish.

**Muhim cheklov:** bu hujjat ZIP-1 yoki ZIP-2ning to‘liq nusxasi emas va ularning o‘rnini bosmaydi. Faqat quyida sanalgan Library arxiv obyektlari xom bayt darajasida tekshirildi. Qolgan arxivlarning ichki tarkibi tekshirildi deb da’vo qilinmaydi.

## 1. GitHub branch va oldingi audit holati

Tekshiruvdan oldin:

- Repository: `qwerasdfzxc0311/finzanjir-app`.
- Audit branch: `finzanjir-knowledge-audit-2026-11`.
- Android asos branch: `finzanjir-android-v1`.
- Oldingi audit HEAD `12ec0023e64ca9257126a696fd9853dee59f98e1` bilan audit branch compare natijasi: **identical**; demak, yangi yozuvdan oldingi branch HEAD aynan shu commit edi.
- Android asos SHA: `f38e0b7253c915e50f84ffe1053a9e40aec12733`.
- Android bilan compare: audit branch **46 commit ahead / 0 behind**.
- Compare'dagi 22 ta faylning barchasi `docs/knowledge_audit/` ichida; `app/` yoki Android asset o‘zgarishi yo‘q.
- Ushbu hisobot yo‘li yozishdan oldin 404 bilan tekshirildi; fayl mavjud emas edi.

## 2. Library ZIP inventari

`files.list` orqali Library'dagi ZIP turidagi fayllarning to‘liq metadata ro‘yxati sahifalandi:

- Jami: **95 ta ZIP obyekt**.
- `model_generated=false`: **8 ta**.
- `model_generated=true`: **87 ta**.
- Keyingi cursor yo‘q; metadata ro‘yxati tugagan.

Quyidagi aniq asl manba nomlari 95 ta ro‘yxatda topilmadi:

- ZIP-1: `Finzanjir konsepsiyasi va qoshimcha malumotlar hujjatlar (1).zip`.
- ZIP-2: `FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip`.

Bu nomlarning yo‘qligi Library ro‘yxati doirasidagi natija; boshqa nomdagi arxivni avtomatik ravishda original deb qabul qilishga ruxsat bermaydi.

## 3. Xom bayt bilan tekshirilgan ZIP obyektlari

Joriy tekshiruvda 13 ta Library ZIP obyekti materializatsiya qilinib, SHA-256 va ZIP katalogi tekshirildi. Ular 7 ta alohida arxiv bayt mazmuniga ega; qo‘shimcha ravishda 24-Complete ichidagi nested ZIP avvalgi `Finzanjir vlar joylangan.zip` hashiga teng chiqdi. Barcha ochilgan ZIPlar uchun CRC tekshiruvi xatosiz tugadi.

| Arxiv nomi / nusxalar | Bayt | SHA-256 | Ichki element | Xulosa |
|---|---:|---|---:|---|
| `FINZANJIR_24_7_DOMAIN_SOURCE_PERF_CANDIDATE_v2.zip`, `(1)`, `(2)` | 92,128 | `5be3eee00a06595bfd32e55cf6b27fd59f4bdd8a25f47ea9b754422353c8323d` | 9 | 3 ta Library nusxasi baytma-bayt aynan bir xil; candidate paket |
| `FINZANJIR_24_8_DOMAIN_DEEPENING_CANDIDATE.zip`, `(1)`, `-2` | 36,056 | `c9fa7cf37193366708e80f6fa49e92a574094ad29ba06f97a6a281cbfe56cb2e` | 7 | 3 ta Library nusxasi baytma-bayt aynan bir xil; candidate paket |
| `FINZANJIR_24_9_DOMAIN_SWEEP_CANDIDATE.zip`, `(1)` | 89,990 | `11a51c5a9fec81b8562a4662e7af56b869762a758007d5d4eeb3fbb48f7b3ba7` | 14 | 2 ta Library nusxasi baytma-bayt aynan bir xil; candidate paket |
| `FINZANJIR_V203_FINAL_RUNTIME_AND_FILE_ROUTER_REPAIR.zip`, `(1)` | 1,017,017 | `5834f39e9e03aba51b892286468ecd0bb97038b13dee4f1623a2f396c92aba19` | 1 | 2 ta Library nusxasi baytma-bayt aynan bir xil; bitta HTML |
| `FINZANJIR_V91_EVIDENCE_BASED_KNOWLEDGE.zip` | 96,993 | `945d0781ecf19aeaeecf0f37dcddbbea5bf06fcc381d0f76f44201adfa9f5b63` | 1 | Bitta HTML; candidate |
| `FINZANJIR_24_COMPLETE_CANDIDATE.zip` | 57,201,141 | `1ff259c2fdd5bec6cadfb69064b7b18374c335df8318b762be6f1754de72d99a` | 155 | Katta downstream candidate; ZIP-1/ZIP-2 emas |
| `FINZANJIR_7042_RESTORE_CANONICAL_CANDIDATE.zip` | 2,074,113 | `1d4e13fe34373b456379b4198b2bdcc133f24f4c09b343849680db97668ce443` | 44 | 7,042 yozuvli restore candidate; ZIP-1/ZIP-2 emas |

Oldin chuqur tekshirilgan `Finzanjir vlar joylangan.zip`:

- Bayt hajmi: 16,052,379.
- SHA-256: `2294f3b54f85258b75efb95059b6d8d100717aec9167906ceefcb507ff83b390`.
- Oldingi auditda: 66 ta HTML element.
- 24-Complete ichidagi `source/Finzanjir vlar joylangan.zip` nested elementi ham aynan shu SHA-256 berdi. Demak, 24-Complete shu oldingi HTML snapshot arxivini ichiga oladi; bu ZIP-1/ZIP-2ni topganimizni anglatmaydi.

Archive-level aynan takror nusxalar **o‘chirilmaydi yoki birlashtirilmaydi**. Har bir Library obyektining o‘z file IDsi va kelib chiqish izi alohida qoladi; bir xil SHA faqat bayt mazmuni tengligini ko‘rsatadi.

## 4. 24.7 / 24.8 / 24.9 candidate paketlarining qatlam tasnifi

Uch candidate JSON to‘plamida jami **209 ta** deepening/source-enrichment karta bor:

| Paket | Karta soni | Domain taqsimoti |
|---|---:|---|
| 24.7 | 32 | physics 8; mathematics 8; finance 8; cybersecurity 8 |
| 24.8 | 65 | chemistry 9; biology 8; medicine 8; astronomy 8; earth_science 8; geography 8; history 8; philosophy 8 |
| 24.9 | 112 | ecology, agriculture, sociology, economics, law, business, communication, literature, art, music, pharmacology, automotive, mobile, quantum — har birida 8 |

209/209 kartada `status=CANDIDATE`. 209/209 kartada `provenance.source_refs` va `provenance.requires_author_review` mavjud. Bu mustaqil tasdiq emas; aksincha, review hali talab qilinishini ko‘rsatadi.

Ushbu 209 kartaning yuqori darajadagi record obyektlarida quyidagi maydonlar **0/209**:

- `approval`;
- `author_attestation`;
- `independent_review`;
- `privacy_scope`;
- `source_locator`;
- `source_version`;
- `language`.

Recordlarda `id`, `domain`, `layer`, `status`, `provenance`, `content_contract`, `safety` mavjud. `provenance.source_refs` URL manbalarini beradi, lekin PDF sahifa/DOCX paragraf/jadval/slayd kabi original source locator o‘rnini bosmaydi.

Alohida `bank_finance_literacy_24_6_candidate.json` faylida **39 ta** `banking_financial_literacy` kartasi bor; barchasi `CANDIDATE`, provenance bor, lekin `approval`, `author_attestation`, `independent_review`, `privacy_scope`, `source_locator`, `source_version`, `language` maydonlari yo‘q. Bu umumiy moliyaviy savodxonlik qatlami; FINZANJIRning bank-firibgarlik qoidalari yoki hamkor bank siyosati deb talqin qilinmaydi.

**Tasnif qarori:** 24.7/24.8/24.9 materiallari umumiy ta’lim/ensiklopediya yoki moliyaviy savodxonlik candidate qatlamida alohida turishi kerak. Ular FINZANJIR domain KBga avtomatik qo‘shilmaydi. Source URL mavjudligi ekspert tasdig‘i yoki bank vakolati degani emas.

## 5. 24-Complete candidate paketi

Arxiv: `FINZANJIR_24_COMPLETE_CANDIDATE.zip`.

- 155 ZIP entry, shundan 133 fayl va katalog yozuvlari.
- Fayl turlari: 64 HTML, 51 JSON, 2 DOCX, 2 APK, 6 MD, 1 JSONL, 2 TXT, 2 JS, 1 nested ZIP, 1 SH, 1 PY.
- PDF, PPTX va PNG yo‘q; demak ZIP-1 manifestidagi 14 hujjat + 6 PNG tarkibiga mos emas.
- Nested ZIP — `Finzanjir vlar joylangan.zip`; SHA-256 oldingi 66-HTML arxiv bilan aynan mos.
- Ikki DOCX member boshqa nomlarda, lekin ikkalasining SHA-256 qiymati `f1c579b3194a6a2833593081be55874de9dbe622ec1b8a19d752a782d26a4bf4`. Bu paket ichidagi exact duplicate; ikkala original member path saqlanadi.
- `tests/large_reasoning_suite.jsonl` 25,070,452 bayt va 100,000 satr. Bu test/regression materiali; faol bilimga import qilinmaydi.

Bu paketning HTML/JSON/Android artefaktlari va nested eski ZIPi uni ZIP-1 yoki ZIP-2ga aylantirmaydi. U alohida downstream candidate arxiv sifatida qoladi.

## 6. 7042 restore candidate paketi

Arxiv: `FINZANJIR_7042_RESTORE_CANONICAL_CANDIDATE.zip`.

- 44 fayl: 27 JSON, 10 MD, 7 JS; nested ZIP yo‘q.
- Ichidagi `MASTER_MANIFEST.json` holati: `CANDIDATE_MERGE_GATE_PASS_NOT_RELEASED`; Android release false.
- `RESTORE_7042_MANIFEST.json`: `RESTORE_CANDIDATE_NOT_AUTHORITATIVE`; original_records 7,042; restored_text_records 1,641; remaining_empty_text 0; usul — mavjud structured fieldlarni deterministik canonicalization qilish, yangi tashqi fakt qo‘shmaslik; keyingi gate — deep source recovery + duplicate/conflict audit + retrieval regression.
- `SOURCE_INVENTORY.json` boshqa arxivni nomlaydi: `FINZANJIR_MASTER_25_1_V210_ANDROID_TERMUX_SAFE_WRAPPER_FOUNDER_MISSION_APK_FIXED_CANDIDATE.zip`; unda 422 entry, 63 HTML, 2 APK, 212 JSON qayd etilgan va policy “historical source only; no historical runtime copied”.
- ZIP-1 manifestidagi V14 PDF, 16 qatlam DOCX/PDF, qo‘shimcha talablar PDF va fuqaro xavfsizligi DOCX nomlari ushbu source inventory'da topilmadi.

Bu 7,042 yozuvli hosila restore candidate; ZIP-2ning 7,053 source record / 4,671 active index original arxivi sifatida qabul qilinmaydi. 10K test fayllari ham test-only bo‘lib qoladi.

## 7. ZIP-1 va ZIP-2 bo‘yicha yakuniy identifikatsiya

- ZIP-1ning oldingi manifesti 20 elementni (14 hujjat + 6 PNG) qayd etadi. Tekshirilgan nomzod arxivlarning hech biri bu tarkibni takrorlamadi.
- ZIP-2ning oldingi auditida 224 element va ikkita asosiy JSON korpusi qayd etilgan. Tekshirilgan nomzodlar orasida shu to‘liq tarkibni beradigan arxiv topilmadi.
- 24-Complete va 7042 restore paketlari alohida hosila candidate paketlar; ulardagi manba inventarlari ZIP-1/ZIP-2 original source snapshotlari emas.
- 95 ta ZIPning nom/metadata ro‘yxati to‘liq ko‘rildi, ammo 95 tasining hammasi xom bayt bilan ochib tekshirilmadi. Ushbu hujjatda faqat aniq sanalgan arxivlar bo‘yicha ichki katalog va checksum dalili bor.

**Qaror:** asl ZIP-1 va ZIP-2 Library ro‘yxatida hozircha topilmadi. Hech bir boshqa arxiv ularning o‘rniga qabul qilinmaydi. Original ZIP-1/ZIP-2 qayta mavjud bo‘lmaguncha ularning archive-level checksum'i, to‘liq matni, barcha sahifa/paragraf/jadval/slayd lokatorlari va item-by-item crosswalk tasdiqlangan deb aytilmaydi.

## 8. O‘zgarmas himoyalar va bajarilmagan ishlar

- Hech qanday bilim yozuvi Android KBga qo‘shilmadi, o‘chirilmadi yoki canonical yozuvga birlashtirilmadi.
- Archive-level exact duplicate nusxalar o‘chirilmagan; original Library file ID/path aloqalari saqlanadi.
- Test savollari/test JSONL faol bilimga ko‘chirilmaydi.
- Umumiy ensiklopediya va bank moliyaviy savodxonligi FINZANJIR fraud-domain qoidalaridan alohida.
- Author attestation, independent review, privacy scope va source locator yo‘qligi tasdiq bor degani emas; bular ochiq metadata bo‘shliqlari.
- SINBAD/ATMOS va muallif-only/private/historical materiallar faol FINZANJIR KBga ko‘chirilmaydi.
- BM25, Qwen yoki tashqi katta model APKga qo‘shilmadi.
- Bank karta yoki tranzaksiyasini avtomatik bloklash mexanizmi taklif qilinmadi; bank qarori bank vakolatida qoladi.
- Kotlin kodi, JSON assetlar, manifest, APK, Android/V3/V4/main branchlari o‘zgartirilmadi; build va qurilma sinovi bajarilmadi.

### Keyingi ochiq vazifalar

1. ZIP-1 va ZIP-2 asl baytlarini qayta olish va archive-level SHA-256 hisoblash.
2. ZIP-1ning 20 elementli manifestini har bir original faylning bayt hajmi/SHA-256 hamda sahifa/paragraf/jadval/slayd lokatorlari bilan qayta tasdiqlash.
3. ZIP-2ning 224 elementli katalogi, 7,053 source record va 4,671 active indexni original JSON bilan qayta tekshirish.
4. ZIP-2dagi 188 FINZANJIR-domain yozuvning individual ID va metadata maydonlarini tiklash.
5. ZIP-1/ZIP-2 va Android 1,121 yozuv orasida item-by-item crosswalk tugatish.
6. Exact/near duplicate, contradiction, supersession, test-only, general encyclopedia, author-only/private, historical/archive va FINZANJIR-domain reyestrlarini inson ko‘rigidan o‘tkazish.
7. Barcha original ID/provenance bog‘lanishini saqlaydigan, mazmun yo‘qolmaganini isbotlovchi merge ledger tayyorlash.

**Yakuniy holat:** bu 2026-12-01 Library ZIP candidate triage hisobotidir; ZIP-1/ZIP-2 to‘liq crosswalki yoki integratsiya ruxsati emas.
