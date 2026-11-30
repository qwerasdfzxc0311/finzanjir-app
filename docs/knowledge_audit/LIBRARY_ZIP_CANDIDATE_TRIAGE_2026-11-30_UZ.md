# FINZANJIR — Library ZIP candidate triage (2026-11-30)

**Maqsad:** ZIP-1 va ZIP-2 asl manbalarini almashtirib yuborish xavfini kamaytirish uchun Library'dagi nomi yoki konteksti yaqin ikki ZIP nomzodining ichki katalogini tekshirish.

**Holat:** faqat arxiv katalogi va bayt checksum tekshirildi. ZIP-1 yoki ZIP-2 deb qabul qilinmadi. Hech qanday bilim integratsiyasi bajarilmadi.

## 1. Branch va audit hujjatlari tekshiruvi

Tekshiruvdan oldingi GitHub holati:

- Repository: `qwerasdfzxc0311/finzanjir-app`.
- Audit branch: `finzanjir-knowledge-audit-2026-11` — mavjud.
- Android asos branch: `finzanjir-android-v1` — mavjud.
- Android baseline SHA: `f38e0b7253c915e50f84ffe1053a9e40aec12733`.
- Compare: audit branch **45 commit ahead / 0 behind**.
- Compare'dagi 21 ta faylning barchasi `docs/knowledge_audit/` ichida.
- Yangi triage fayli yozishdan oldin branchda mavjud emasligi 404 javobi bilan tekshirildi.

Oldingi audit hujjatlari, jumladan `ZIP1_SOURCE_MANIFEST_SHA256_UZ.md`, `ZIP_CROSSWALK_FINDINGS_UZ.md`, `DUPLICATE_REGISTER_UZ.md` va Android scope/provenance auditlari qayta o‘qildi. Ushbu hisobot ularning o‘rnini bosmaydi.

## 2. ZIP-1 uchun ma’lum manba mezoni

Mavjud `ZIP1_SOURCE_MANIFEST_SHA256_UZ.md` 20 ta arxiv elementini qayd etadi:

- 14 ta hujjat va 6 ta PNG;
- PDF, DOCX, PPTX va PNG formatlari;
- V14 konsepsiyasi — 164 sahifa;
- 16 qatlam chuqur tushuntirish — 305 paragraf, 3 jadval, 24 qator;
- 16 qatlam talablar/sinov PDF — 4 sahifa;
- boshqa signal, FDP, texnik arxitektura, AI va tarixiy hujjatlar.

Manifestdagi 20 ta chiqarilgan fayl baytlarining yig‘indisi: **11,107,000 bayt**. Bu ZIP arxivining o‘z hajmi yoki checksum'i emas. Manifestda alohida original ZIP-1 archive-level SHA-256 ko‘rsatilmagan.

## 3. Library'da tekshirilgan nomzod A

**Fayl:** `Finzanjir vlar joylangan.zip`

- Library file ID: `file_00000000e0f4824697c8b0ec291b9b96`
- Hajmi: 16,052,379 bayt
- Arxivning SHA-256: `2294f3b54f85258b75efb95059b6d8d100717aec9167906ceefcb507ff83b390`
- Ichki elementlar: **66 ta**
- Umumiy ochilgan hajm: **73,307,489 bayt**
- Ichki elementlarning barchasi HTML fayllar; ko‘rinadigan nomlar asosan 2026-10-03…2026-10-05 oralig‘idagi V-seriya snapshotlari va test HTML/JSON hisobotlari.
- Ichki katalogda ZIP-1 manifestidagi 20 ta nisbiy yo‘l va PDF/DOCX/PPTX/PNG to‘plami yo‘q.
- Ichki katalogda ZIP-2 uchun kutilgan 224 faylli paket yoki `unified_candidate_cards_full_source.json` / `unified_knowledge_index.json` nomlari ko‘rinmadi.
- Ichki katalogda nested ZIP topilmadi.

**Qaror:** bu arxiv V-seriya HTML snapshotlar to‘plami sifatida qayd etiladi. ZIP-1 yoki ZIP-2 o‘rniga ishlatilmaydi.

## 4. Library'da tekshirilgan nomzod B

**Fayl:** `FINZANJIR_ALL_IN_ONE.zip`

- Library file ID: `file_000000004f688246a1d3588b8b67dda2`
- Hajmi: 464,643 bayt
- Arxivning SHA-256: `3b2adc417c804fc56b833708a7107c48da97c78715d367686dd85c5cf9ac9161`
- Ichki elementlar: **1 ta**
- Ichki fayl: `FINZANJIR_ALL_IN_ONE.html`
- Ochilgan hajmi: 2,103,409 bayt
- ZIP-1 manifestidagi 20 faylli hujjat/rasm tarkibi yo‘q.
- ZIP-2 uchun qayd etilgan 224 faylli korpus tarkibi yo‘q.

**Qaror:** bu bitta HTML faylli paket. ZIP-1 yoki ZIP-2 deb qabul qilinmaydi.

## 5. Asl ZIP-1 / ZIP-2 bilan taqqoslash chegarasi

Library inventarida 95 ta ZIP fayl qaytdi. Aniq quyidagi nomlar topilmadi:

- `Finzanjir konsepsiyasi va qoshimcha malumotlar hujjatlar (1).zip` — ZIP-1;
- `FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip` — ZIP-2.

Nomzod A va B ichki kataloglari ularning o‘rnini bosa olmasligi aniqlandi. Bu tekshiruv faqat ushbu ikki nomzodga tegishli; boshqa barcha 95 ZIP ichidagi barcha baytlar tekshirildi degani emas.

ZIP-2 bo‘yicha oldingi auditda qayd etilgan 224 fayl, 7,053 source record va 4,671 active index sonlari shu nomzod arxivlardan qayta tasdiqlanmadi.

## 6. Provenance va saqlash qarori

- Nomzod ZIPlar o‘zgartirilmadi.
- Arxivlardan bilim yozuvlari olinmadi yoki Android KBga qo‘shilmadi.
- Original ZIP-1/ZIP-2 checksum'i taxmin qilinmadi.
- Nomzod arxiv checksum'lari faqat aynan shu Library fayllarining baytlariga tegishli.
- Fayl nomi yoki loyiha mavzusining o‘xshashligi manba identifikatsiyasi uchun yetarli emas.
- Hech qanday ID canonical yozuvga birlashtirilmadi; original ID/provenance yo‘qotilmadi.

## 7. Keyingi ochiq vazifa

1. Aniq ZIP-1 va ZIP-2 asl fayllarini topish yoki qayta olish.
2. Har bir original arxiv uchun archive-level SHA-256 hisoblash.
3. ZIP-1ning 20 elementli manifestini arxivdan chiqarilgan fayl yo‘llari, bayt hajmi va per-file SHA-256 bilan qayta tasdiqlash.
4. ZIP-2ning 224 elementli katalogini va ikkita asosiy JSON korpusini original baytlar bilan tekshirish.
5. Shundan keyin item-by-item crosswalk, duplicate/conflict reyestri va mazmun saqlanishini isbotlovchi merge ledgerni davom ettirish.

**Yakuniy qaror:** bugungi ikki Library ZIP nomzodi ZIP-1 yoki ZIP-2 emas. Asl manbalar topilmaguncha crosswalk to‘liq deb e’lon qilinmaydi va integratsiya boshlanmaydi.

Android Kotlin kodi, JSON asset, manifest, APK, V3, V4 va `main` branchlariga tegilmadi. BM25/Qwen yoki tashqi katta model qo‘shilmadi. Bank karta/tranzaksiyasini avtomatik bloklash taklif qilinmadi. SINBAD/ATMOS va private/archive materiallar faol FINZANJIR KBga ko‘chirilmagan.
