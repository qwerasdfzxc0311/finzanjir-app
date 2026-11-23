# FINZANJIR Android — raw JSON, scope va retrieval auditi

**Sana:** 2026-11-23  
**Audit branch:** finzanjir-knowledge-audit-2026-11  
**Asos branch:** finzanjir-android-v1  
**Maqom:** Android assetining raw JSON parse’i va Kotlin kodiga tayangan statik audit; ZIP-1/ZIP-2 original arxivlarining qayta tekshiruvi emas.

## 1. Tekshiruv dalillari

| Obyekt | Branch / yo‘l | Git blob SHA | Natija |
|---|---|---|---|
| Bilim JSON | Android / app/src/main/assets/finzanjir_knowledge.json | fc57872f98b33ecec0d182e58354f63ee9d4b7c1 | Raw blob olindi va JSON parse qilindi |
| Kotlin qidiruv kodi | Android / app/src/main/java/uz/finzanjir/mobile/FinzanjirKnowledgeBase.kt | 1f49c0752412afdd9a075001c336dd214c0af7b0 | To‘liq matn statik ko‘rildi |
| Manifest | Android / app/src/main/assets/knowledge_manifest.json | a946e6292d4b1bd65b570b414a70694107f5e2c1 | 1,121 yozuv va record type taqsimoti bilan mos |
| 26 ID crosswalk | Audit / ANDROID_SINBAD_ATMOS_26_RECORD_SCOPE_CROSSWALK_2026-11-20_UZ.md | 38f8f8d2c448e4c77cfd6834ce1a8d3bb459e6be | 26 noyob ID Android JSON bilan solishtirildi |

Git blob SHA qiymatlari Git obyekt identifikatoridir; ular ZIP yoki original hujjatning SHA-256 checksumlari deb talqin qilinmaydi.

## 2. Android JSON inventari

Raw JSON yozuvlari: **1121**.  
Noyob ID: **1121**; takrorlangan ID: **0**.  
Bo‘sh ID: **0**; bo‘sh text: **0**.  
Exact text duplicate guruhlari: raw matnda **0**, NFKC + lowercase + whitespace normalizationdan keyin **0**.

Bu tekshiruv exact duplicate uchun. Near-duplicate, semantik o‘xshashlik va ziddiyatlar bu yugurishda baholanmadi.

### 2.1. Record type

| Record type | Soni |
|---|---:|
| book_page_candidate | 820 |
| v14_page_candidate | 164 |
| ai_architecture_candidate | 42 |
| legacy_candidate | 33 |
| book_chapter_summary_candidate | 24 |
| project_concept_candidate | 22 |
| layer_catalog_candidate | 16 |

### 2.2. Source package

| Source package | Soni |
|---|---:|
| FINZANJIR Yagona Tizim Kitobi — 25 bobli integratsiyalashgan ishchi kitob | 844 |
| FINZANJIR_KONSEPSIYA_V14.pdf | 164 |
| FINZANJIR V14 / AI V1 / V317 audit / v4 source audit | 42 |
| FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip | 33 |
| FINZANJIR v4 repository documentation | 22 |
| FINZANJIR v4 arxitektura va 16 qatlam katalogi | 16 |

### 2.3. Approval va til

- Language: uz=1121.
- Approval: candidate_not_authoritative=1121.
- Barcha 1121 yozuv candidate_not_authoritative maqomida; bu ekspert, bank yoki rasmiy tasdiq emas.

### 2.4. JSON schema maydonlari va qamrovi

Raw JSONda kuzatilgan kalitlar: approval, id, language, record_status, record_type, source_id, source_package, source_page, source_path, source_section, source_version, text.

| Maydon | To‘ldirilgan yozuv |
|---|---:|
| id | 1121 |
| text | 1121 |
| language | 1121 |
| approval | 1121 |
| record_status | 1121 |
| record_type | 1121 |
| source_id | 1121 |
| source_package | 1121 |
| source_version | 1121 |
| source_section | 1121 |
| source_path | 1121 |
| source_page | 164 |

Quyidagi alohida maydonlar raw JSONda yo‘q: domain, authority, privacy_scope, access_scope, author_attestation, independent_review, content_hash. Paragraph/table-row/slide locator uchun alohida strukturali maydon ham topilmadi. Bu maydonlar yo‘qligi manba matnida bunday farqlar yo‘q degani emas; ularni ushbu assetdan ishonchli ajratib bo‘lmaydi.

957 yozuvda alohida source_page maydoni yo‘q. Ayrim book yozuvlarida sahifa/segment source_section ichida matn ko‘rinishida bor; shu sababli source_page maydonining yo‘qligi o‘z-o‘zidan locator yo‘q degani emas. Biroq paragraph, table row yoki slide darajasidagi item-by-item locatorlar ushbu schema bilan to‘liq ifodalanmagan.

## 3. ZIP-2 provenance yorlig‘i va sonlarni ajratish

Android JSONda source_package qiymati aynan FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip bo‘lgan **33 ta legacy_candidate** yozuv bor.

Ularning umumiy provenance qiymatlari:
- source_id: SRC-V317-LEGACY-KB;
- source_path: finzanjir_v3/knowledge_uz.json;
- source_version: V317 legacy index; original per-record version not preserved;
- approval: candidate_not_authoritative.

Bu 33 yozuv Android assetida ZIP-2 deb ko‘rsatilgan manbaga bog‘langan legacy importdir. Bu 33 yozuv V317 auditida qayd etilgan 188 FINZANJIR-domain yozuvi bilan teng emas; Android JSONda domain maydoni yo‘qligi sababli 33 yozuvning domain a’zoligini qayta hisoblash mumkin emas. ZIP-2ning original baytlari va checksumlari ham ushbu yugurishda qayta olinmadi.

## 4. SINBAD/ATMOS atamalari bo‘yicha raw record tekshiruvi

Raw JSON text maydonida SINBAD yoki ATMOS atamasi uchraydigan **26** yozuv topildi:
- 25 bobli Yagona Tizim Kitobidan: **17** yozuv;
- V14 sahifa yozuvlaridan: **9** yozuv.

Mavjud 2026-11-20 crosswalk hujjatidagi 26 noyob IDning barchasi Android JSONda topildi; topilmagan ID: **0**.

Atama uchrashi butun record faqat shu mavzuga tegishli ekanini isbotlamaydi. Ayrim page/segmentlar aralash mazmunli bo‘lishi mumkin. Shu sababli bu ro‘yxat yakuniy delete-list emas, inson ko‘rigi uchun term-hit inventaridir.

| Original ID | Source path | Source section / locator | Source version |
|---|---|---|---|
| BOOK25-CH15 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 15-bob, PDF pages 190-194 | 2026 integrated working book; PDF version in Library |
| BOOK25-P167-S01 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 13-bob, PDF page 167, segment 1 | 2026 integrated working book; PDF version in Library |
| BOOK25-P17-S02 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 02-bob, PDF page 17, segment 2 | 2026 integrated working book; PDF version in Library |
| BOOK25-P189-S03 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 14-bob, PDF page 189, segment 3 | 2026 integrated working book; PDF version in Library |
| BOOK25-P190-S01 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 15-bob, PDF page 190, segment 1 | 2026 integrated working book; PDF version in Library |
| BOOK25-P191-S01 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 15-bob, PDF page 191, segment 1 | 2026 integrated working book; PDF version in Library |
| BOOK25-P192-S01 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 15-bob, PDF page 192, segment 1 | 2026 integrated working book; PDF version in Library |
| BOOK25-P192-S02 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 15-bob, PDF page 192, segment 2 | 2026 integrated working book; PDF version in Library |
| BOOK25-P192-S03 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 15-bob, PDF page 192, segment 3 | 2026 integrated working book; PDF version in Library |
| BOOK25-P193-S01 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 15-bob, PDF page 193, segment 1 | 2026 integrated working book; PDF version in Library |
| BOOK25-P193-S02 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 15-bob, PDF page 193, segment 2 | 2026 integrated working book; PDF version in Library |
| BOOK25-P193-S03 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 15-bob, PDF page 193, segment 3 | 2026 integrated working book; PDF version in Library |
| BOOK25-P194-S01 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 15-bob, PDF page 194, segment 1 | 2026 integrated working book; PDF version in Library |
| BOOK25-P194-S02 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 15-bob, PDF page 194, segment 2 | 2026 integrated working book; PDF version in Library |
| BOOK25-P194-S03 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 15-bob, PDF page 194, segment 3 | 2026 integrated working book; PDF version in Library |
| BOOK25-P197-S02 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 16-bob, PDF page 197, segment 2 | 2026 integrated working book; PDF version in Library |
| BOOK25-P284-S01 | FINZANJIR_YAGONA_YAXLIT_KITOB_25_BOB.pdf | 21-bob, PDF page 284, segment 1 | 2026 integrated working book; PDF version in Library |
| V14-P002 | FINZANJIR_KONSEPSIYA_V14.pdf#page=2 | Original PDF sahifasi 2 | V14 / 2026 |
| V14-P014 | FINZANJIR_KONSEPSIYA_V14.pdf#page=14 | Original PDF sahifasi 14 | V14 / 2026 |
| V14-P092 | FINZANJIR_KONSEPSIYA_V14.pdf#page=92 | Original PDF sahifasi 92 | V14 / 2026 |
| V14-P112 | FINZANJIR_KONSEPSIYA_V14.pdf#page=112 | Original PDF sahifasi 112 | V14 / 2026 |
| V14-P113 | FINZANJIR_KONSEPSIYA_V14.pdf#page=113 | Original PDF sahifasi 113 | V14 / 2026 |
| V14-P114 | FINZANJIR_KONSEPSIYA_V14.pdf#page=114 | Original PDF sahifasi 114 | V14 / 2026 |
| V14-P115 | FINZANJIR_KONSEPSIYA_V14.pdf#page=115 | Original PDF sahifasi 115 | V14 / 2026 |
| V14-P116 | FINZANJIR_KONSEPSIYA_V14.pdf#page=116 | Original PDF sahifasi 116 | V14 / 2026 |
| V14-P128 | FINZANJIR_KONSEPSIYA_V14.pdf#page=128 | Original PDF sahifasi 128 | V14 / 2026 |

## 5. Kotlin retrieval yo‘li — scope muammosi

FinzanjirKnowledgeBase.kt dagi Record modeli id, text, approval, sourceId, sourceVersion, sourceSection, sourcePath va recordType maydonlarini oladi. JSONdagi language, source_package va source_page runtime Record modeliga olinmaydi. domain, privacy_scope, access_scope, author_attestation va independent_review maydonlari esa JSONning o‘zida ham yo‘q.

Oddiy savol uchun search() barcha yuklangan records ro‘yxatida mapNotNull orqali ballash bajaradi. Ushbu yo‘lda source_package, domain, privacy yoki access_scope bo‘yicha exclude/filter sharti ko‘rinmadi. Maxsus L01–L16 so‘rovlari uchun qatlam katalogi alohida tanlanadi, lekin oddiy qidiruvda barcha record_type’lar qatnashishi mumkin.

### 5.1. Kotlin ballash qoidasi bo‘yicha statik replay

Android JSON yozuvlari va Kotlin qidiruv ballash qoidasi asosida, Latin atamalar bilan ikki so‘rov qayta hisoblandi. Har ikkala so‘rovda stop-word “nima” chiqariladi; natijalar top-5 bilan cheklanadi.

- “SINBAD nima?” — top-5: BOOK25-CH15, BOOK25-P17-S02, BOOK25-P167-S01, BOOK25-P189-S03, BOOK25-P190-S01.
- “ATMOS nima?” — top-5: BOOK25-CH15, BOOK25-P17-S02, BOOK25-P167-S01, BOOK25-P189-S03, BOOK25-P190-S01.
- Har bir ko‘rsatilgan natija uchun ball: 6.

Bu Kotlin scoring algoritmining JSON ustidagi statik replay’i; Android qurilmasida runtime yoki UI testi emas. Natija hozirgi asset/kod kombinatsiyasida ushbu term-hit yozuvlari faol qidiruvdan qaytishi mumkinligini ko‘rsatadi.

**Qaror:** foydalanuvchining “SINBAD/ATMOS faol FINZANJIR KBga aralashmasin” talabi bilan joriy Android qidiruv doirasi o‘rtasida tasdiqlangan nomuvofiqlik bor. Hech qanday yozuv o‘chirilmaydi yoki qidiruvdan kod orqali chiqarilmaydi; audit tugamaguncha bu faqat qayd va tavsiya bo‘lib qoladi.

## 6. Xavfsiz keyingi ko‘rik

1. 26 term-hit recordning to‘liq matni va atrofidagi sahifa/segment konteksti original PDF bilan solishtirilsin.
2. Aralash mazmunli sahifa/segmentlar butunlay tashlab yuborilmasin; kerak bo‘lsa asl matnni saqlagan holda fragment-level crosswalk tuzilsin.
3. Har bir fragment uchun FINZANJIR domain, historical/archive, author-only/private yoki restricted-review doirasi inson tomonidan belgilanmaguncha active retrievalga kiritish qarori berilmasin.
4. ZIP-2dagi 33 legacy record uchun original source archive qayta olinib, original record ID, version va source checksum tasdiqlansin.
5. Yangi schema’da domain, authority, author_attestation, independent_review, privacy_scope va access_scope alohida maydonlarda yuritilsin; bo‘sh qiymatlar taxmin bilan to‘ldirilmasin.
6. Near-duplicate va contradiction ko‘rigi alohida davom ettirilsin; exact duplicate yo‘qligi semantik ziddiyat yo‘qligini anglatmaydi.

## 7. O‘zgartirilmagan narsalar va integratsiya qarori

- Android JSON asseti, Kotlin kodi, manifest va APK o‘zgartirilmadi.
- V3, V4 va main branchlariga yozuv kiritilmadi.
- Hech qanday record o‘chirilmagan, qisqartirilmagan yoki birlashtirilmagan.
- Test savollari bilimga qo‘shilmadi.
- BM25, Qwen yoki tashqi katta model qo‘shilmadi.
- Bank karta/tranzaksiyasini avtomatik bloklash taklif qilinmadi; bank qarori bank vakolatida qoladi.
- Build, install va qurilma runtime testi bajarilmadi.
- ZIP-1/ZIP-2 original baytlari to‘liq tekshirildi yoki source text to‘liq ko‘chirildi degan da’vo yo‘q.

**Yakuniy holat:** Android raw JSONning 1,121 yozuvi qayta parse qilindi; 26 SINBAD/ATMOS term-hit ID crosswalk bilan mos keldi va amaldagi qidiruv algoritmi ularni qaytara olishi statik replay bilan ko‘rsatildi. To‘liq original-source crosswalk, near-duplicate/conflict review va mazmun saqlanishini isbotlovchi merge ledger tayyor emas. Bilim integratsiyasi bloklangan; keyingi kod o‘zgarishidan oldin alohida reja va foydalanuvchi tasdig‘i talab qilinadi.
