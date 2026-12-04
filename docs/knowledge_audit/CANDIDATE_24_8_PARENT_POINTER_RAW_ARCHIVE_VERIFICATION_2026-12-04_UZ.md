# FINZANJIR — 24.8 parent pointer raw-archive verification

**Sana:** 2026-12-04  
**Repository:** qwerasdfzxc0311/finzanjir-app  
**Branch:** finzanjir-knowledge-audit-2026-11  
**Maqom:** raw candidate archive verification; no source/runtime/KB changes.

## 1. Branch va oldingi audit holati

GitHub compare:
- base: `finzanjir-android-v1`
- head: `finzanjir-knowledge-audit-2026-11`
- yozishdan oldin: 51 commit ahead, 0 behind.
- merge base: `f38e0b7253c915e50f84ffe1053a9e40aec12733`.
- 25 branchlararo faylning barchasi `docs/knowledge_audit/` ichida.
- 24.8 evidence-boundary hujjati blob SHA: `b6c88e8d564df110cdc2e1de68feaa8394930d8c`.

## 2. Bugun topilgan raw archive nomzodi

Library fayli: `FINZANJIR_24_7_STRENGTHENED_WITH_24_8_24_9_DATA_CHECKED.zip`  
Library file ID: `file_0000000069d88246b88bd6019f574064`  
Hajmi: 162,908 bayt  
Archive SHA-256: `c1e9d17f44c53f6c80ce2638913bf2f14990c2913ace14bd61086103b684a4bd`  
ZIP entries: 17; `testzip()` natijasi: `None` (CRC tekshiruvida xato topilmadi).

Bu arxiv nomi va tarkibi sabab ZIP-1 yoki ZIP-2 deb qabul qilinmaydi. U faqat 24.5/24.8/24.9 candidate paketlarini birlashtirgan qo‘shimcha audit manbasi sifatida ishlatildi.

## 3. 24.8 raw JSON dalili

Archive path: `knowledge/domain_deepening_24_8.json`  
Extracted bytes: 158,763  
SHA-256: `596410b3f474afa2252ef784a4ccbef4597ffbc466ef408db1769fe07dd944f1`  
JSON root: `version,status,authoritative_write,card_count,domains,cards,rules`  
`cards` ichidagi SRC248 yozuvlar: 65.

Raw JSON bo‘yicha:
- barcha 65/65 yozuvda `parent_card_id` maydoni mavjud;
- barcha 65/65 qiymat aynan `R245-7122128233401c69`;
- bu natija oldingi candidate parse natijasini bevosita raw JSON bilan tasdiqlaydi.

Misol yozuvlar:
- `SRC248-2403adc569965104` — chemistry / atomic_structure;
- `SRC248-bbbe1893a9e3dcee` — biology / cell_structure;
- `SRC248-d14deb88dab163b9` — medicine / health_system;
- `SRC248-b6390e89719b90cb` — astronomy / solar_system.

## 4. Parent target tekshiruvi

Archive path: `knowledge/real_knowledge_expansion_24_5_candidate.json`  
Extracted bytes: 1,496,346  
SHA-256: `6a0de19923e9843cac7b197411cb052bf708186aee7cc803631e983d0d05f8ea`.

Target `R245-7122128233401c69` aynan bir marta topildi:
- path: `$.cards[8]`;
- domain: `physics`;
- concept: `motion`;
- status: `CANDIDATE`;
- provenance: `source_refs: []`, `requires_author_review: true`;
- content contract: `source_backed_status: SOURCE_REVIEW_REQUIRED`.

Shunday qilib, raw archive 65 ta 24.8 child yozuvning barchasi physics/motion candidate yozuviga bog‘langanini va targetning o‘zi source_refs bo‘sh, author review talab qiladigan candidate ekanini tasdiqlaydi.

## 5. Dalil asosidagi xulosa

**Tasdiqlangan:** 24.8 raw JSON ichidagi 65 ta child recordning parent pointerlari bir xil physics/motion IDga yo‘naltirilgan. Ularning domain/concept qiymatlari chemistry, biology, medicine, astronomy, earth science, geography, history va philosophy guruhlariga tarqalgan.

**Aniqlangan integrity anomaly:** bitta parent pointerning 8 xil domain guruhidagi 65 yozuv uchun umumiy ishlatilishi semantik parent-child mosligi muammosini ko‘rsatadi. Bu avtomatik ravishda har bir child mazmuni noto‘g‘ri degani emas; ammo parent munosabati tekshirilmaguncha ishonchli hierarchy deb ko‘rsatilmasligi kerak.

**Hali noma’lum:** to‘g‘ri parentlar qaysi bo‘lishi kerakligi. Arxivda ushbu 65 yozuv uchun alternativ parent mapping isboti topilmadi. Hech qanday parent ID avtomatik almashtirilmadi.

## 6. Cheklovlar va keyingi ish

- Ushbu arxiv ZIP-1/ZIP-2 o‘rnini bosmaydi.
- Raw JSONning to‘liq matni GitHubga ko‘chirilmagan; faqat tekshiruv metama’lumoti va dalil xulosasi qayd etildi.
- ZIP-1ning 20 elementli original arxivi va ZIP-2ning 224 elementli original arxivi alohida tiklanishi kerak.
- 65 child uchun to‘g‘ri parent mapping faqat original source yoki inson ekspert ko‘rigi bilan belgilanadi.
- Near-duplicate, ziddiyat va boshqa candidate yozuvlar o‘zgartirilmadi.
- Test savollari bilimga ko‘chirilmaydi.

## 7. Himoya va scope

Faqat ushbu audit hujjati qo‘shiladi. Android/Kotlin kodi, Android JSON assetlari, manifest, APK, `finzanjir-android-v1`, V3, V4 va `main` o‘zgartirilmaydi. BM25/Qwen/tashqi katta model qo‘shilmaydi. Bank karta/tranzaksiyasini avtomatik bloklash mexanizmi taklif qilinmaydi. SINBAD/ATMOS faol FINZANJIR KBga kiritilmaydi.