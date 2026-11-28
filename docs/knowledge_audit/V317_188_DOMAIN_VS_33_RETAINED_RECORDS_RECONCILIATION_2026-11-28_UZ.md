# V317: 188 FINZANJIR-domain inventory va repositoryda saqlangan 33 karta o‘rtasidagi tafovut auditi

**Sana:** 2026-11-28  
**Repository:** `qwerasdfzxc0311/finzanjir-app`  
**Audit branch:** `finzanjir-knowledge-audit-2026-11`  
**Android baseline:** `finzanjir-android-v1`  
**Maqom:** mavjud GitHub hosila dalillarini qayta tekshirish; ZIP-2 original arxivi va 4,671 yozuvli active index qayta olinmagan.

## 1. Branch va audit papkasi boshlang‘ich holati

- Audit branch HEAD: `333c3c26280cab78fbbc3f55342e9cfecdaa096c`.
- Android baseline HEAD: `f38e0b7253c915e50f84ffe1053a9e40aec12733`.
- GitHub compare natijasi: audit branch Android baseline'dan 43 commit oldinda, 0 commit ortda.
- Compare natijasida branchlararo farq 20 ta audit hujjati bilan cheklangan; audit papkasidan tashqaridagi farq aniqlanmadi.
- Audit papkasi va recursive Git tree tekshirildi; ushbu hisobot yo‘li oldindan mavjud emas edi.
- Asosiy Android, V3, V4 va main branchlarga yozish amalga oshirilmadi.

## 2. 188 yozuvli aggregate inventar: arifmetik tekshiruv

Mavjud `docs/knowledge_audit/V317_FINZANJIR_DOMAIN_AUDIT_UZ.md` hujjatida ZIP-2 active indexidagi `domain=finzanjir` bo‘lgan 188 yozuv uchun uchta mustaqil metadata kesimi berilgan.

### 2.1. `kind` taqsimoti

| kind | Qayd etilgan son |
|---|---:|
| multilingual_query_pattern | 45 |
| finzanjir_specific_card | 36 |
| multilingual_knowledge_card | 30 |
| problem_model | 26 |
| founder_multilingual_mission | 10 |
| unclassified_knowledge_record | 8 |
| domain_alias | 6 |
| specific_learning_card | 5 |
| domain_learning_card | 5 |
| html_explicit_qa | 5 |
| finzanjir_multilingual_foundation | 5 |
| founder_multilingual_bio | 4 |
| multilingual_domain_alias | 2 |
| architecture_knowledge | 1 |
| **Jami** | **188** |

### 2.2. `approval` taqsimoti

| approval | Qayd etilgan son |
|---|---:|
| candidate | 134 |
| unclassified | 40 |
| author_confirmed_project_philosophy | 10 |
| author_visible_on_direct_request | 4 |
| **Jami** | **188** |

### 2.3. `authority` taqsimoti

| authority | Qayd etilgan son |
|---|---:|
| candidate_learning | 75 |
| source_unclassified | 40 |
| source_derived_candidate | 33 |
| author_provided | 14 |
| model_generated_candidate | 10 |
| index_metadata | 8 |
| project_source_synthesis | 5 |
| source_derived_or_architecture_candidate | 3 |
| **Jami** | **188** |

### 2.4. Til taqsimoti

| language | Qayd etilgan son |
|---|---:|
| und | 65 |
| uz | 30 |
| en | 25 |
| ru | 23 |
| kaa | 23 |
| kk | 22 |
| **Jami** | **188** |

**Tekshiruv natijasi:** barcha to‘rtta agregat jadvalning arifmetik yig‘indisi 188 ga teng. Bu jadval ichidagi sonlar izchilligini tasdiqlaydi, ammo individual 188 recordni qayta sanash yoki ularning original IDlarini tekshirish o‘rnini bosmaydi.

## 3. Repositoryda real saqlangan V317 hosila JSON

Tekshirilgan fayl:

- Path: `finzanjir_v3/knowledge_uz.json`
- Git blob SHA: `5ad2ebd8f2cc580396382a17a7d11aa5cc18ff37`
- JSON parse: muvaffaqiyatli.
- Record count: 33.
- Original ID prefiksi bo‘yicha: 24 ta `FZ24-...`, 9 ta `FINZ-P-...`.
- Har bir recordda `approval=candidate_not_authoritative`.
- Har bir recordda `language=uz`.
- Har bir recordda `source_package=FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip`.

### 3.1. 33 recordning individual ID ro‘yxati

| № | Original ID |
|---:|---|
| 1 | FZ24-61bb2e79bc62e1 |
| 2 | FZ24-7617799e9c8a03 |
| 3 | FZ24-641842224e9de7 |
| 4 | FZ24-1d82be6db19171 |
| 5 | FZ24-27d282456c6526 |
| 6 | FZ24-9af1970d1a4943 |
| 7 | FZ24-71ad6dd5f5ec34 |
| 8 | FZ24-1db21d3bc5a4dc |
| 9 | FZ24-4afa53ae99c992 |
| 10 | FZ24-45de13c42bdea1 |
| 11 | FZ24-d23d6299f8e1b9 |
| 12 | FZ24-a1bf2d05a3589f |
| 13 | FZ24-6e61f0fcde2fc1 |
| 14 | FZ24-1f1119e4890c65 |
| 15 | FZ24-7a297a3e5609f0 |
| 16 | FZ24-49ebb208c785dc |
| 17 | FZ24-c8d765f18dbf51 |
| 18 | FZ24-810b1f6770c13a |
| 19 | FZ24-ffbe522b3691d7 |
| 20 | FZ24-998082633dc408 |
| 21 | FZ24-9711afe12cadd7 |
| 22 | FZ24-534f2f478527e3 |
| 23 | FZ24-4eb36bb26b8842 |
| 24 | FZ24-dd3a91ae8ccf05 |
| 25 | FINZ-P-evidence |
| 26 | FINZ-P-human_review |
| 27 | FINZ-P-prototype_boundary |
| 28 | FINZ-P-fallback |
| 29 | FINZ-P-privacy |
| 30 | FINZ-P-current_data |
| 31 | FINZ-P-risk_verdict |
| 32 | FINZ-P-bank_boundary |
| 33 | FINZ-P-uncertainty |

## 4. 33 record va Android 33 legacy audit o‘rtasidagi qayta solishtirish

Mavjud Android audit fayli:

- Path: `docs/knowledge_audit/ANDROID_V317_LEGACY_33_RECORD_SOURCE_GAP_AUDIT_2026-11-24_UZ.md`
- Git blob SHA: `9ec60c827505f91fe310c86bb18186dfc0388db1`.

Ushbu audit faylida 33 original ID uchun alohida bo‘lim va to‘liq text maydoni mavjud. V3 JSONdagi 33 ID va ularning text maydonlari shu 33 bo‘lim bilan qayta taqqoslandi.

| Tekshiruv | Natija |
|---|---:|
| V3 JSON record | 33 |
| Android auditdagi ID bo‘limlari | 33 |
| ID kesishmasi | 33/33 |
| Text aynan teng | 33/33 |
| Text farqi aniqlangan | 0 |
| Audit bo‘limida topilmagan ID | 0 |

**Chegara:** Androidning katta `app/src/main/assets/finzanjir_knowledge.json` fayli ushbu seansda GitHub file-fetch orqali matn sifatida qaytmadi (bo‘sh kontent qaytdi). Shu sababli yuqoridagi 33/33 natija V3 JSON bilan avvalgi Android audit hujjatida saqlangan record matnlarini solishtirishdir; Android JSONning o‘zini bugun to‘liq qayta yuklab, mustaqil qayta parse qilish deb talqin qilinmasin.

## 5. 33 recordning metadata bo‘shliqlari

V3 JSONdagi barcha 33 recordda faqat quyidagi besh maydon mavjud:

`id`, `text`, `language`, `approval`, `source_package`.

Quyidagi maydonlar 33/33 recordda yo‘q:

| Maydon | Yetishmaydi |
|---|---:|
| `domain` | 33 |
| `kind` | 33 |
| `authority` | 33 |
| `access` / `access_scope` | 33 |
| `visibility` | 33 |
| `privacy_scope` | 33 |
| `author_attestation` | 33 |
| `independent_review` | 33 |
| `source_id` | 33 |
| `source_path` | 33 |
| `source_version` | 33 |
| `source_section` / `source_page` / `source_anchor` | 33 |
| `source_hash` / `content_hash` | 33 |
| `status` | 33 |

Bu holat 33 recordning mazmuni noto‘g‘ri degani emas. Ularning ZIP-2 ichidagi aniq original lokatori, domen turi, authority va maxfiylik doirasi ushbu JSONdan tiklanmaydi.

## 6. 188 va 33 sonlari orasidagi munosabat — hal qilinmagan

Mavjud `V317_SOURCE_AUDIT_UZ.md` hujjati 33 ta o‘zbekcha FINZANJIR bilim kartasi tanlab olinganini va butun 4,671 yozuvli V317 active index ko‘r-ko‘rona import qilinmaganini qayd etadi.

Shu sababli:

1. 188 — ZIP-2 active indexidagi `domain=finzanjir` aggregate soni.
2. 33 — repositoryda saqlangan V317 hosila JSON kartalari soni.
3. 33 soni `authority=source_derived_candidate` agregatidagi 33 soniga teng, ammo bu raqamlar bir xil original record IDlar ekanini isbotlovchi item-level mapping mavjud emas.
4. 188−33=155 farqni “yo‘qolgan yozuvlar” deb atash mumkin emas. 33 yozuv tanlangan subset; qolgan 155 yozuvning repositoryga ko‘chirilishi yoki ko‘chirilmasligi haqida individual ID dalili yo‘q.
5. V3 JSONda `domain` va `kind` maydonlari bo‘lmagani sababli 33 yozuvning har birini 188 yozuvli inventorydagi aniq qatorga bog‘lab bo‘lmaydi.

**Qat’iy xulosa:** 188 yozuvli aggregate inventory arifmetik jihatdan izchil, ammo individual recordlar bo‘yicha qayta tasdiqlanmagan. Repositoryda esa 33 ta tanlangan V317 karta saqlangan va ularning 33/33 ID hamda matni oldingi Android audit yozuvi bilan mos. Bu 188 yozuvning to‘liq crosswalki emas.

## 7. Xavfsiz tasnif va qarorlar

- 33 record `candidate_not_authoritative` holatida qoladi.
- 188 yozuvli aggregate sonlar hech bir recordni avtomatik authoritative qilmaydi.
- Query pattern va aliaslar factual knowledge bilan aralashtirilmasligi kerak.
- Author bio/mission materiallari uchun alohida ruxsat va maxfiylik doirasi talab qilinadi.
- `unclassified` yozuvlar karantinda qolishi kerak.
- `model_generated_candidate` yozuvlar mustaqil ko‘riksiz tasdiqlangan bilimga ko‘tarilmaydi.
- Near-duplicate va ziddiyatli matnlar o‘chirilmaydi yoki birlashtirilmaydi.
- Test savollari bilim yozuvlariga aylantirilmaydi.
- Bank kartasi/tranzaksiyasini FINZANJIR avtomatik bloklashi taklif qilinmaydi; qaror bank vakolatida qoladi.
- BM25 yoki Qwen/tashqi katta model APKga qo‘shilmaydi.
- SINBAD/ATMOS faol FINZANJIR KBga qo‘shilmaydi.

## 8. Dalil manbalari va checksum chegarasi

| Dalil | Path | Git blob SHA |
|---|---|---|
| V3 33-record JSON | `finzanjir_v3/knowledge_uz.json` | `5ad2ebd8f2cc580396382a17a7d11aa5cc18ff37` |
| V317 domain aggregate audit | `docs/knowledge_audit/V317_FINZANJIR_DOMAIN_AUDIT_UZ.md` | `b1b129a9e816547f4bda24de2af07c330be4a004` |
| V317 source audit | `finzanjir_v3/V317_SOURCE_AUDIT_UZ.md` | `99ed89903bf9b35cc50b6efabdfec8fd64a32b22` |
| Android 33-record audit | `docs/knowledge_audit/ANDROID_V317_LEGACY_33_RECORD_SOURCE_GAP_AUDIT_2026-11-24_UZ.md` | `9ec60c827505f91fe310c86bb18186dfc0388db1` |
| Android manifest | `app/src/main/assets/knowledge_manifest.json` | `a946e6292d4b1bd65b570b414a70694107f5e2c1` |

Git blob SHA — repositorydagi fayl obyektining identifikatori; u original ZIP-2 arxivining SHA-256 qiymati emas. ZIP-2 original arxivi va 4,671 yozuvli active index ushbu tekshiruv uchun mavjud bo‘lmagani sababli ularning checksumlari qayta hisoblanmadi.

## 9. Keyingi ochiq vazifa

1. ZIP-2 original arxivini va 4,671 yozuvli active indexni olish.
2. `domain=finzanjir` bo‘lgan 188 recordni original IDlari bilan qayta parse qilish.
3. Har bir 188 record uchun `kind`, `approval`, `authority`, `language`, `access_scope`, `privacy_scope`, `author_attestation`, `independent_review`, `source locator` va content checksumni item-by-item qayd etish.
4. 33 V3 karta IDlari bilan 188 original record orasida aniq ID mapping mavjudligini tekshirish; mos kelmagan yozuvlarni taxmin bilan bog‘lamaslik.
5. 188 recordni ZIP-1ning 1,216 source unitlari bilan bog‘lash.
6. Near-duplicate va contradiction reyestrini inson ko‘rigi uchun tayyorlash.

ZIP-2 originali va barcha crosswalk dalillari mavjud bo‘lmaguncha merge ledger yakunlanmaydi. Bilim integratsiyasi, Android asset/kod o‘zgarishi va APK build boshlanmaydi.
