# FINZANJIR Android — 16 qatlam qidiruvi statik simulyatsiyasi

**Sana:** 2026-11-26  
**Asos branch:** `finzanjir-android-v1`  
**Audit branch:** `finzanjir-knowledge-audit-2026-11`  
**Maqom:** Kotlin algoritmi va Android JSON asseti asosidagi statik simulyatsiya; APK/runtime/qurilma sinovi emas.  
**Qaror:** qidiruv yo‘li 16 qatlam IDlarini topadi va source metadata qaytaradi; bu qatlamlar implementatsiya qilinganini, ekspert tasdig‘ini yoki original ZIP-1 hujjatlari to‘liq import qilinganini isbotlamaydi.

## 1. Branch va manba yaxlitligi

Yozishdan oldingi tekshiruv:

- Audit branch HEAD: `ca3fed0ab0439fce2738c56a28abb7deefd9b75e`.
- Android asos branch HEAD/common base: `f38e0b7253c915e50f84ffe1053a9e40aec12733`.
- Compare: audit branch Android branchidan 41 commit oldinda, 0 commit ortda.
- Branchlararo farq: 18 fayl; barchasi `docs/knowledge_audit/` ichida. `app/`, V3, V4 yoki `main` fayllariga audit branch tomonidan o‘zgarish kiritilmagan.
- Repository permission snapshot: push/admin ruxsati mavjud.
- Yangi audit fayli yozishdan oldin uning yo‘li audit branchida mavjud emasligi tekshirildi.

Android asos branchidan o‘qilgan Git obyektlari:

| Obyekt | Git blob SHA | Git obyektidagi hajm / qayd |
|---|---|---:|
| `app/src/main/assets/finzanjir_knowledge.json` | `fc57872f98b33ecec0d182e58354f63ee9d4b7c1` | 2,207,149 bayt |
| `app/src/main/assets/knowledge_manifest.json` | `a946e6292d4b1bd65b570b414a70694107f5e2c1` | 6,697 bayt |
| `app/src/main/java/uz/finzanjir/mobile/FinzanjirKnowledgeBase.kt` | `1f49c0752412afdd9a075001c336dd214c0af7b0` | 7,941 bayt |
| `app/src/main/java/uz/finzanjir/mobile/MainActivity.kt` | `7e144cfae3765b360800ea5338ca1fc76f8dd9b3` | 14,627 bayt |
| `finzanjir_v4/LAYER_CATALOG_SOURCE_UZ.md` | `183bc807a9c8db6e2313bb70603cf62992bd9c00` | 4,988 bayt |

JSON blob to‘liq olindi va parse qilindi: 1,121 yozuv, shundan 16 tasi `record_type=layer_catalog_candidate`. 16 qatlam IDlari noyob.

## 2. Sinov usuli

`FinzanjirKnowledgeBase.kt` algoritmi tashqi runtime ishlatmasdan qayta bajariladigan statik simulyatsiya sifatida takrorlandi:

- L01–L16 ID regexi: Kotlin 46–48-qatorlar;
- qatlam ID bo‘yicha aniq tanlash: 50–55-qatorlar;
- umumiy qidiruvdagi token-overlap balli: 57–68-qatorlar;
- javob va manba satrlarini tuzish: 71–80-qatorlar;
- source metadata o‘qilishi: `Record` modeli va JSON loader.

Simulyatsiya savollari audit testlari sifatida ishlatildi. Ular bilim JSONiga, APKga yoki boshqa faol KB qatlamiga qo‘shilmadi.

## 3. L01–L16 item-by-item qidiruv natijasi

Har bir qatlam uchun `Lxx nimani anglatadi?` savoli ishlatildi.

| So‘rov | Qaytgan record ID | Matnda PLANNED | Approval | Source section |
|---|---|---|---|---|
| L01 nimani anglatadi? | `V4-L01` | Ha | candidate_not_authoritative | L01 layer catalogue row |
| L02 nimani anglatadi? | `V4-L02` | Ha | candidate_not_authoritative | L02 layer catalogue row |
| L03 nimani anglatadi? | `V4-L03` | Ha | candidate_not_authoritative | L03 layer catalogue row |
| L04 nimani anglatadi? | `V4-L04` | Ha | candidate_not_authoritative | L04 layer catalogue row |
| L05 nimani anglatadi? | `V4-L05` | Ha | candidate_not_authoritative | L05 layer catalogue row |
| L06 nimani anglatadi? | `V4-L06` | Ha | candidate_not_authoritative | L06 layer catalogue row |
| L07 nimani anglatadi? | `V4-L07` | Ha | candidate_not_authoritative | L07 layer catalogue row |
| L08 nimani anglatadi? | `V4-L08` | Ha | candidate_not_authoritative | L08 layer catalogue row |
| L09 nimani anglatadi? | `V4-L09` | Ha | candidate_not_authoritative | L09 layer catalogue row |
| L10 nimani anglatadi? | `V4-L10` | Ha | candidate_not_authoritative | L10 layer catalogue row |
| L11 nimani anglatadi? | `V4-L11` | Ha | candidate_not_authoritative | L11 layer catalogue row |
| L12 nimani anglatadi? | `V4-L12` | Ha | candidate_not_authoritative | L12 layer catalogue row |
| L13 nimani anglatadi? | `V4-L13` | Ha | candidate_not_authoritative | L13 layer catalogue row |
| L14 nimani anglatadi? | `V4-L14` | Ha | candidate_not_authoritative | L14 layer catalogue row |
| L15 nimani anglatadi? | `V4-L15` | Ha | candidate_not_authoritative | L15 layer catalogue row |
| L16 nimani anglatadi? | `V4-L16` | Ha | candidate_not_authoritative | L16 layer catalogue row |

**Natija:** 16/16 so‘rov kutilgan record IDni topdi. Har bir javob manba satrida quyidagi qiymatlar chiqadi:

- `source_id=SRC-V4-LAYER-CATALOG`;
- `source_version=V1 source catalogue; v4 repository snapshot 2026-11-09`;
- tegishli `Lxx layer catalogue row`;
- `source_path=finzanjir_v4/LAYER_CATALOG_SOURCE_UZ.md`;
- `approval=candidate_not_authoritative`.

Har bir qatlam matnida `PLANNED` holati bor. Bu holat alohida strukturali metadata maydoni emas, matn tarkibida ifodalangan.

## 4. Umumiy va chegara so‘rovlari

| So‘rov | Statik natija |
|---|---|
| `16 qatlam` | 16/16 qatlam qaytdi |
| `barcha qatlam` | 16/16 qatlam qaytdi |
| `qatlamlar` | 16/16 qatlam qaytdi |
| `L1 nima?` | `V4-L01` ga normallashtirildi |
| `L01 nima?` | `V4-L01` |
| `L16 nima?` | `V4-L16` |
| `V4-L01 nima?` | `V4-L01` |
| `L17 nima?` | yetarli dalil topilmadi |
| `L001 nima?` | yetarli dalil topilmadi |

Uch umumiy so‘rovda ham barcha 16 yozuvning approval holati candidate, matn holati PLANNED. Qidiruv natijasi “MOS YOZUV TOPILDI” deb belgilaydi, chunki algoritmning ball chegarasi bajarilgan. Bu **retrieval mosligi**; kalibrlangan ishonch foizi, faktik to‘g‘rilik, ekspert tasdig‘i yoki implementatsiya dalili emas.

## 5. UI ko‘rinishi bo‘yicha statik kuzatuv

`MainActivity.kt`:

- 94–110-qatorlarda “16 qatlam” ekrani 16 nomni statik ro‘yxat sifatida ko‘rsatadi.
- Ekranda “Katalog ko‘rsatilishi to‘liq implementatsiya degani emas” degan umumiy ogohlantirish bor.
- Ushbu statik ro‘yxatda har bir qatlam yonida alohida `PLANNED`, source ID yoki source locator ko‘rsatilmaydi.
- AI yordamchi javob kartasi 157–167-qatorlarda javob matni, source satrlari, retrieval holati va `notice` ni ko‘rsatadi.
- Shuning uchun qatlamning individual `PLANNED` matni va provenance’i AI qidiruvi orqali ko‘rinadi; statik katalog ekranida esa per-layer provenance/maqom paneli yo‘q.

`FinzanjirKnowledgeBase.kt` dagi `Record` modeli ID, matn, approval, source ID/version/section/path va record type maydonlarini o‘qiydi. 16 qatlam yozuvlarida `author_attestation`, `independent_review`, `privacy_scope` va `source_page` maydonlari mavjud emas. Shu sababli UI ularni alohida ko‘rsata olmaydi.

## 6. Ochiq source-count nomuvofiqligi

Mavjud repository hujjatlarida 16 qatlam talab/sinov reyestri bo‘yicha bir xil bo‘lmagan ID diapazonlari uchraydi:

- `finzanjir_v4/LAYER_CATALOG_SOURCE_UZ.md` sarlavhasida L01–L16 va REQ-001…REQ-016 deb yozilgan.
- `docs/knowledge_audit/ZIP1_ANDROID_FULL_CROSSWALK_UZ.md` oldingi inventarizatsiyada REQ-001…024, TEST-001…024 va DEC-01…10 qayd etilganini bildiradi; REQ-017/TEST-017 va REQ-024/TEST-024 mappingi ochiq qolganini ham qayd qiladi.

Bu ikki yozuvni hozircha bitta diapazonga keltirib bo‘lmaydi. Asl talab/sinov PDF qayta olinib, barcha REQ/TEST/DEC IDlari sahifa va jadval lokatorlari bilan tekshirilishi kerak. Audit hujjatlaridagi raqamlar asl PDF o‘rnini bosmaydi.

## 7. ZIP-1 / ZIP-2 asl manbalari mavjudligi

Library inventari 3 sahifada to‘liq ko‘rib chiqildi: jami 276 element. Conversation surface’da biriktirilgan fayl yo‘q. Quyidagi aniq nomlar topilmadi:

- ZIP-1: `Finzanjir konsepsiyasi va qoshimcha malumotlar hujjatlar (1).zip`;
- ZIP-2: `FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip`;
- `FINZANJIR_16_QATLAM_CHUQUR_TUSHUNTIRISH_V3_TUZATILGAN.docx`;
- `FINZANJIR_16_QATLAM_TALABLAR_VA_SINOVLAR_REYESTRI.pdf`;
- `FINZANJIR_BILIM_AUDIT_BATCH_2026-11-09.zip`.

Boshqa nomdagi FINZANJIR arxivlari ushbu original manbalar o‘rniga qabul qilinmadi. Shu sababli original ZIP checksumlari va DOCX/PDF sahifa-paragraf-jadval lokatorlari bugun qayta hisoblanmadi.

## 8. Qaror va keyingi ish

1. 16 qatlam ID qidiruvi statik algoritm darajasida 16/16 mos keldi.
2. AI qidiruv javobida source ID/version/section/path va candidate approval ko‘rinadi; `PLANNED` matni javobning o‘zida saqlangan.
3. Statik 16 qatlam ekrani per-layer source/PLANNED maqomini ko‘rsatmaydi; bu UI audit topilmasi, lekin hozir kodga tuzatish kiritilmaydi.
4. “MOS YOZUV TOPILDI” retrieval natijasini bildiradi, faktik yoki ekspert tasdig‘ini emas.
5. REQ/TEST/DEC ID diapazoni bo‘yicha audit hujjatlari o‘rtasidagi tafovut asl PDF bilan hal qilinishi kerak.
6. ZIP-1/ZIP-2 va 16 qatlam original DOCX/PDF mavjud emasligi sababli to‘liq source crosswalk hamda merge ledger tayyor emas.

**O‘zgartirilmagan:** Android Kotlin kodi, MainActivity, JSON asset, manifest, APK, V3/V4/main branchlar. Build, emulator va real qurilma sinovi bajarilmadi. Test savollari faqat ushbu audit qaydida qoldi; KBga qo‘shilmadi. Hech qanday record o‘chirilmadi, qisqartirilmadi yoki birlashtirilmadi.

**Integratsiya qarori:** BLOKLANGAN. Barcha original source itemlar crosswalk qilinmaguncha, duplicate/conflict reyestri tekshirilmaguncha va mazmun saqlanganini isbotlovchi merge ledger tayyor bo‘lmaguncha kod yoki bilim integratsiyasiga o‘tilmaydi.
