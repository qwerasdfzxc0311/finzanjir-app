# FINZANJIR — 16 qatlam REQ/TEST/DEC reyestri: scope reconciliation

**Sana:** 2026-11-27  
**Audit branch:** finzanjir-knowledge-audit-2026-11  
**Asos branch:** finzanjir-android-v1  
**Audit turi:** mavjud GitHub audit artefaktlarini o‘zaro tekshirish; asl PDF/ZIP qayta ochilmadi.  
**Qaror:** 4 sahifa, 13 candidate chunk, 16 qatlam va REQ/TEST/DEC diapazonlari turli hisob birliklari. Hozirgi dalillar to‘liq item-by-item mappingni isbotlamaydi.

## 1. Ish boshlanishidagi branch va repository nazorati

- Audit branch qidiruvda mavjud.
- Repository: qwerasdfzxc0311/finzanjir-app.
- Joriy repository ruxsat snapshotida push=true va admin=true.
- Compare: finzanjir-android-v1 → finzanjir-knowledge-audit-2026-11: **42 commit oldinda, 0 commit ortda**.
- Compare qaytargan 19 ta branchlararo faylning barchasi docs/knowledge_audit/ ichida. app/, Android assetlari yoki V3/V4 ishlab turgan fayllari branchlararo farqda yo‘q.
- Android asos branchning compare bazasi: f38e0b7253c915e50f84ffe1053a9e40aec12733.
- Ushbu yangi audit fayli yo‘li yozishdan oldin tekshirildi: mavjud emas.

Bu tekshiruv main, V3 yoki V4 branchlariga yozuv kiritmagan.

## 2. O‘zaro solishtirilgan dalillar

| Dalil | GitHub fayl / blob SHA | Unda qayd etilgan holat |
|---|---|---|
| ZIP-1 source manifest | docs/knowledge_audit/ZIP1_SOURCE_MANIFEST_SHA256_UZ.md — 81bfebc9b4eb34f340fe4bd603182adab734ddff | 16 qatlam talab/sinov PDF: 255,129 bayt; 4 sahifa; 16,666 belgi; qayd etilgan SHA-256: 0fd4780c1f3ab4f0db2fbd1796e37b0d48b73c1f74d64da888328b568376beee |
| ZIP-1 aggregate crosswalk | docs/knowledge_audit/ZIP1_ANDROID_FULL_CROSSWALK_UZ.md — 806bd30a3957ee4e608d77a16d63848b92012580 | Ushbu PDF uchun 4 source unit; 0 yuqori, 4 qisman leksik moslik, 0 mos dalil topilmagan |
| Extraction reconciliation | docs/knowledge_audit/EXTRACTION_MANIFEST_RECONCILIATION_2026-11-14_UZ.md — fcff07e96938d771d2fb8d06e49cead073b233f5 | PDF uchun items=4, new_chunks=13; candidate manifest chars=16,659 |
| V4 layer catalogue | finzanjir_v4/LAYER_CATALOG_SOURCE_UZ.md — 183bc807a9c8db6e2313bb70603cf62992bd9c00 | 16 ta L01–L16 katalog qatori; sarlavhada REQ-001…REQ-016 manbasi ko‘rsatilgan |
| 2026-11-26 query audit | docs/knowledge_audit/ANDROID_16_LAYER_QUERY_STATIC_SIMULATION_2026-11-26_UZ.md — 7f09e4f39ff70c45e4ceb5ceea912438af49936a | 16/16 qatlam ID qidiruvi statik simulyatsiyada mos kelgan; original PDF mavjud emasligi va REQ/TEST/DEC mappingi ochiq qolgan |

Yuqoridagi blob SHA qiymatlari GitHub’dagi hosila audit fayllarining blob identifikatorlari. PDFning original SHA-256 qiymati esa avvalgi ZIP-1 manifestida qayd etilgan qiymat bo‘lib, ushbu yugurishda qayta hisoblanmadi.

## 3. Nega 4, 13, 16 va 24 sonlari bir-biriga zid deb bo‘lmaydi?

### 3.1. To‘rtta sahifa — source unit sanog‘i

ZIP-1 source manifestida reyestr PDF 4 sahifali deb qayd etilgan. ZIP1_ANDROID_FULL_CROSSWALK hujjatidagi “4 source unit” ham sahifa darajasidagi birlik sanog‘idir. Bu talablar yoki testlar soni emas.

### 3.2. O‘n uchta candidate chunk — extraction bo‘linishi

EXTRACTION_MANIFEST_RECONCILIATION faylida shu PDF uchun 4 source page va 13 candidate chunk qayd etilgan. Bir sahifadan bir nechta chunk chiqishi mumkin. Shuning uchun 13 chunkni 13 ta talab, 13 ta test yoki 13 ta qaror deb talqin qilib bo‘lmaydi.

Mavjud reconciliation matni PAGE<n> anchorlari va chunk_index orqali farqlash mumkinligini aytadi, lekin har bir chunk ichidagi matn oralig‘i va individual REQ/TEST/DEC IDlar bilan to‘liq mappingni bermaydi. Ushbu yugurishda candidate JSONLning o‘zi mavjud bo‘lmagani sababli 13 chunk qayta parse qilinmadi.

### 3.3. O‘n olti qatlam — katalog qatorlari

V4 katalogi L01–L16 bo‘yicha 16 qator beradi va manba sifatida REQ-001…REQ-016 diapazonini ko‘rsatadi. Katalogning o‘zida REQ-017/TEST-017 hamda REQ-024/TEST-024 uchun qatlam mappingi ochiq qolganligi qayd etilgan.

Bu 16 qatlam katalogi to‘liq 24 talab, 24 test va 10 qaror reyestrining o‘rnini bosadi degani emas. Katalogdagi 16 qator ham 16 ta mustaqil ishlaydigan modul mavjudligini isbotlamaydi: barcha qatorlar PLANNED deb belgilangan.

### 3.4. Yigirma to‘rtta REQ, yigirma to‘rtta TEST va o‘nta DEC

ZIP-1 source manifesti va ZIP_CROSSWALK_FINDINGS auditida REQ-001…REQ-024, TEST-001…TEST-024 hamda DEC-01…DEC-10 diapazonlari qayd etilgan. Bu hozirgi yugurishda original PDF ichidagi har bir ID qayta topildi, uning matni to‘liq o‘qildi yoki uning alohida sahifa/jadval lokatori tasdiqlandi degani emas.

Source manifestining o‘zi noyob ID tokenlari sanog‘i talab bandlari soniga teng deb olinmasligi kerakligini ogohlantiradi. Shu sababli diapazon yozuvi yakuniy item inventory emas.

## 4. Aniqlangan haqiqiy bo‘shliq

Hozircha isbotlanmagan bog‘lanishlar:

1. Har bir REQ-001…REQ-024 uchun original PDF sahifasi, jadval/qator yoki matn oralig‘i.
2. Har bir TEST-001…TEST-024 uchun test maqsadi, kutilgan natija va talab bilan aloqasi.
3. Har bir DEC-01…DEC-10 uchun qaror matni, ochiq/yopiq holati va taalluqli talablar.
4. 13 candidate chunkning har birida qaysi original IDlar va matn segmentlari saqlangani.
5. 16 qatlam katalogidagi har bir Lxx bilan 24 REQ/24 TEST/10 DEC o‘rtasidagi to‘liq relation.
6. PDFdagi jadval, diagramma va vizual kontekstning extraction matniga nisbatan to‘liqligi.

Shu bois hozirgi dalil bilan “24 talab va 24 testning barchasi Android KBga import qilingan” yoki “16 qatlam barcha reyestr bandlarini qamrab oladi” deb aytish mumkin emas.

## 5. Belgilar soni farqi

- ZIP-1 manifestida qayd etilgan: 16,666 belgi.
- Candidate manifestida qayd etilgan: 16,659 belgi.
- Farq: -7 belgi.

Bu kichik farq mazmun yo‘qolganini ham, to‘liq saqlanganini ham o‘z-o‘zidan isbotlamaydi. Hisoblash qoidasi, Unicode normalizatsiyasi, whitespace, sahifa sarlavhalari va jadval kataklarini serializatsiya qilish usuli qayta tekshirilishi kerak.

## 6. Original manba mavjudligi

Ushbu yugurishda Library’dagi ZIP/DOCX/PDF filtri bilan 101 fayl ikki sahifada ko‘rib chiqildi; aniq ZIP-1 arxivi, 16 qatlam talab/sinov PDF’i va 16 qatlam chuqur tushuntirish DOCX’i nomlari topilmadi. Joriy conversation surface’da biriktirilgan fayl soni 0.

Shu sababli:
- original PDF baytlari va SHA-256 qayta tekshirilmadi;
- sahifa tasvirlari ochilmadi;
- 24 REQ, 24 TEST va 10 DEC matni qayta enumeratsiya qilinmadi;
- candidate JSONL chunklari qayta parse qilinmadi.

Boshqa nomdagi FINZANJIR ZIP fayllari ZIP-1 yoki ZIP-2 o‘rniga qabul qilinmadi.

## 7. Holat reyestri

| Tekshiruv obyekti | Holat | Izoh |
|---|---|---|
| PDF fayl nomi va strukturasi | Oldingi manifestda qayd etilgan | Asl fayl qayta ochilmadi |
| PDF SHA-256 | Tarixiy qayd | Ushbu yugurishda qayta hisoblanmadi |
| 4 sahifa | Tarixiy inventar tasdig‘i | Sahifa tasvirlari qayta tekshirilmagan |
| 13 candidate chunk | Oldingi extraction manifestida qayd etilgan | Raw JSONL ushbu yugurishda mavjud emas |
| REQ-001…024 | Diapazon qayd etilgan | Har bir IDning matn/lokatori qayta tasdiqlanmagan |
| TEST-001…024 | Diapazon qayd etilgan | Testlar bilim yozuvi emas; alohida test qatlamida qoladi |
| DEC-01…10 | Diapazon qayd etilgan | Har bir qaror matni va holati item-level tasdiqlanmagan |
| L01–L16 | 16 katalog qatori mavjud | Barcha qatorlar PLANNED; to‘liq REQ/TEST/DEC crosswalk emas |
| Duplicate/conflict | Ushbu PDF uchun yakunlanmagan | Hech narsa merge yoki delete qilinmadi |
| Merge ledger | Tayyor emas | Mazmun saqlanishi isbotlanmagan |

## 8. Keyingi zarur ish tartibi

Original PDF yoki ZIP-1 qayta mavjud bo‘lgach:

1. Arxiv va PDF SHA-256 qiymatlarini original baytlardan qayta hisoblash; oldingi manifest qiymatlari bilan solishtirish.
2. 4 sahifani matn va tasvir bilan tekshirish; jadval/diagramma elementlariga alohida locator berish.
3. PDFdagi barcha REQ, TEST va DEC IDlarni konteksti bilan enumeratsiya qilish; takror tokenlarni alohida band deb sanamaslik.
4. Har bir IDni original sahifa/jadval/qator va tegishli 16 qatlam bilan bog‘lash; noaniq mappingni unresolved qoldirish.
5. 13 candidate chunkning matnini original sahifa segmentlari bilan solishtirish; bir chunk bir nechta IDni qamrasa, barcha IDlarni locator ro‘yxatida saqlash.
6. Exact duplicate, near-duplicate va conflict holatlarini alohida reyestrga yozish; inson ko‘rigisiz birlashtirmaslik.
7. Test savollari va test holatlarini faol bilim yozuvlaridan ajratish.
8. Faqat barcha source itemlar crosswalk qilingach va mazmun saqlanishi isbotlangach merge ledger loyihasini tayyorlash.

## 9. O‘zgartirilmagan narsalar va integratsiya qarori

- Android Kotlin/Compose kodi o‘zgartirilmadi.
- Android JSON asset va manifest o‘zgartirilmadi.
- APK/build/runtime holatiga tegilmadi.
- V3, V4, main va Android asos branchlariga yozilmadi.
- Hech qanday knowledge record o‘chirilmadi, qisqartirilmadi, birlashtirilmadi yoki authoritative deb ko‘tarilmadi.
- Test savollari faol KBga qo‘shilmadi.
- BM25, Qwen yoki tashqi katta model APKga qo‘shilmadi.
- Bank kartasi/tranzaksiyasini avtomatik bloklash taklif qilinmadi; bank vakolati va hamkorlik chegaralari saqlandi.
- SINBAD/ATMOS faol FINZANJIR KBga qo‘shilmadi.

**Yakuniy qaror: integratsiya BLOKLANGAN.** Ushbu reconciliation sonlarning turli birliklarini ajratib berdi, lekin original PDF va item-by-item crosswalk o‘rnini bosa olmaydi. Source text, page/table locators, original ID mapping va merge ledger dalillari bo‘lmaguncha ishlab turgan bilimlar bazasi yoki kodga o‘tilmaydi.
