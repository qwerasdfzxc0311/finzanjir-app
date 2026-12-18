# FINZANJIR — 18-dekabr 2026 Android record-level metadata va source scope qayta auditi

**Repository:** qwerasdfzxc0311/finzanjir-app  
**Audit branch:** finzanjir-knowledge-audit-2026-11  
**Android baseline:** finzanjir-android-v1  
**Maqom:** GitHub remote raw JSON + manifest + Kotlin statik audit; original ZIP-1/ZIP-2 baytlarini ochish yoki APK runtime testi emas.

## 1. Branch va oldingi auditlarni tekshirish

- Audit branch HEAD: `bba0c6338daec0e9ae80bfb3e154011bbae45e9c`
- Android branch HEAD: `f38e0b7253c915e50f84ffe1053a9e40aec12733`
- GitHub compare: audit `ahead_by=65`, `behind_by=0`; 39 ta farqli faylning barchasi `docs/knowledge_audit/` ichida.
- 16-layer/public-scope audit va provenance/privacy field audit fayllari qayta ko‘rildi; bugungi yangi fayl oldindan mavjud emas.
- Repository push/admin permission bor; bu audit branchga yozishga texnik ruxsat, branch protection yo‘qligi esa himoya nazorati mavjud emasligini anglatadi. Protection sozlamasi o‘zgartirilmadi.

## 2. Android raw knowledge JSON — 1,121 yozuvning maydonlar kesimidagi dalili

Tekshirilgan branch/blob:
- Branch: `finzanjir-android-v1`
- Fayl: `app/src/main/assets/finzanjir_knowledge.json`
- Blob SHA: `fc57872f98b33ecec0d182e58354f63ee9d4b7c1`
- JSON parse: muvaffaqiyatli; jami 1,121 record.

| Maydon | Mavjud | Yo‘q |
|---|---:|---:|
| id | 1,121 | 0 |
| text | 1,121 | 0 |
| language | 1,121 | 0 |
| approval | 1,121 | 0 |
| source_id | 1,121 | 0 |
| source_package | 1,121 | 0 |
| source_path | 1,121 | 0 |
| source_version | 1,121 | 0 |
| source_section | 1,121 | 0 |
| source_page | 164 | 957 |
| record_type | 1,121 | 0 |
| record_status | 1,121 | 0 |
| author_attestation | 0 | 1,121 |
| independent_review | 0 | 1,121 |
| privacy_scope | 0 | 1,121 |
| access_scope | 0 | 1,121 |

Barcha 1,121 yozuv `candidate_not_authoritative` approvalda. Bu approval value mavjudligi approved/authoritative tasdiq borligini anglatmaydi.

### Record type taqsimoti

- legacy_candidate: 33
- layer_catalog_candidate: 16
- project_concept_candidate: 22
- ai_architecture_candidate: 42
- book_chapter_summary_candidate: 24
- book_page_candidate: 820
- v14_page_candidate: 164

Source ID bo‘yicha:
- SRC-YAGONA-25B: 844 record (820 page + 24 chapter summary)
- SRC-V14-ORIGINAL: 164 record
- SRC-V317-LEGACY-KB: 33 record
- qolgan V4/AI/architecture/audit source IDlar: 80 record.

## 3. Source locator sifati — mavjud field va haqiqiy lokator farqi

1,121 yozuvning barchasida source_path, source_version, source_section va source_package bor. Biroq bu fieldlar original hujjatdagi aniq itemni topish imkonini har doim bermaydi.

- 164 V14 recordda source_page integer mavjud.
- 33 legacy recordda source_section matni original section/page/version saqlanmaganini ochiq aytadi; shu sababli “field bor” degani original lokator bor degani emas.
- 820 book_page record uchun PDF page locator va 24 chapter summary uchun paragraf/jadval darajasidagi locatorning to‘liq semantik aniqligi bugungi JSON field count bilan isbotlanmaydi.
- 16 qatlam katalogi bo‘yicha oldingi auditdagi 16/16 ID/name match — katalog qatori crosswalki; ZIP-1 deep DOCX (305 paragraf, 3 jadval, 24 jadval qatori) yoki talab/test PDF to‘liq crosswalki emas.

## 4. Oldingi hisobotdagi aniqlik tuzatishi

Raw JSONda `language` barcha 1,121 yozuvda mavjud. Oldingi 16-dekabr/17-dekabr bayonotida language maydoni yo‘qligi aytilgan bo‘lsa, bu noto‘g‘ri umumlashtirish bo‘lgan.

To‘g‘ri ajratish:
- **JSON:** language mavjud (1,121/1,121).
- **Kotlin Record model:** language maydonini parse qilib Record ichida saqlamaydi; source code blob `1f49c0752412afdd9a075001c336dd214c0af7b0`.
- **JSON ham, Kotlin model ham:** author_attestation, independent_review, privacy_scope, access_scope maydonlari yo‘q.

Bu aniqlik tuzatishi audit dalilini yaxshilaydi; Android kodiga o‘zgartirish kiritish uchun ruxsat emas.

## 5. Library archive boundary

Library recursive listingda ko‘plab FINZANJIR ZIP candidate/rebuild/archive fayllari bor. Shu listingda foydalanuvchi belgilagan original “ZIP-1” va “ZIP-2” nomlari/aniq identifikatorlari topilmadi.

Bu quyidagilarni anglatmaydi:
- barcha FINZANJIR ZIPlar yo‘q;
- ko‘rilgan candidate ZIPlar ZIP-1/ZIP-2ning o‘zi;
- ZIP manbalari to‘liq o‘qildi yoki crosswalk qilindi.

Original ZIP-1/ZIP-2ni candidate arxivlardan taxmin bilan almashtirish mumkin emas. Bayt-level SHA-256, to‘liq matn/visual extraction va item locator crosswalk bugun bajarilmadi.

## 6. Ochiq audit vazifalari

1. ZIP-1/ZIP-2 original file identity, byte size va SHA-256ni tasdiqlash.
2. Har original DOCX/PDF/PPTX/PNG item uchun paragraph/page/table/slide/image locator + extraction status crosswalk.
3. 1,121 Android recordni source itemga individual bog‘lash; source path/sectionning aniqligi, version va language saqlanishini tekshirish.
4. Author attestation, independent review, approval, privacy/access scope uchun evidence-based status matrix; noma’lum qiymatni tasdiq deb talqin qilmaslik.
5. Exact duplicate original IDs/provenance canonical lineage; near duplicate/conflict human review register.
6. Public, author-only/private, historical/archive, general encyclopedia, FINZANJIR-domain qatlamlari uchun access/retrieval matrix.
7. Original content, context, tables, visuals va source locators kamaymaganini isbotlovchi merge ledger.

## 7. O‘zgarmas qaror

- Android/V3/V4/main branchlar, Kotlin, JSON asset, manifest va APK o‘zgartirilmadi.
- Hech bir record import, delete, shorten, deduplicate yoki merge qilinmadi.
- Test savollari knowledge bazaga qo‘shilmadi.
- BM25, Qwen yoki tashqi katta model APKga qo‘shilmadi.
- Bank karta/tranzaksiyasini avtomatik bloklash taklif qilinmadi; bank qaror vakolati va hamkorlik chegarasi saqlandi.
- SINBAD/ATMOS faol FINZANJIR KBga qo‘shilmadi.
- Build, device runtime, external provider leakage yoki bank sandbox testlari bajarilmadi.

**Qaror: integratsiya darvozasi yopiq.** Ushbu audit raw JSON field presence va source scope’ni sanaydi, ammo ZIP-1/ZIP-2 original mazmuni to‘liq saqlanganini isbotlamaydi.
