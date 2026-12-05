# FINZANJIR — ZIP-1 → Android crosswalk readiness recheck

**Sana:** 2026-12-05  
**Repository:** qwerasdfzxc0311/finzanjir-app  
**Tekshiruv branchi:** finzanjir-knowledge-audit-2026-11  
**Taqqoslash asosi:** finzanjir-android-v1  
**Maqom:** manifest/source-boundary recheck; item-by-item crosswalk yakunlanmagan. Hech qanday KB yoki runtime o‘zgarishi qilinmadi.

## 1. Branch compare

GitHub compare natijasi:
- base: finzanjir-android-v1
- head: finzanjir-knowledge-audit-2026-11
- audit branch: 52 commit ahead, 0 behind
- merge base / Android baseline: f38e0b7253c915e50f84ffe1053a9e40aec12733
- branchlararo 26 faylning barchasi docs/knowledge_audit/ ichida
- app/, Android assetlari va Kotlin runtime bo‘yicha branchlararo farq yo‘q.

## 2. Android manifestning bevosita qayta o‘qilishi

Fayl: app/src/main/assets/knowledge_manifest.json  
Branch: finzanjir-android-v1  
Blob SHA: a946e6292d4b1bd65b570b414a70694107f5e2c1

Manifest record_count = 1,121. records_by_type yig‘indisi ham 1,121:
- legacy_candidate: 33
- layer_catalog_candidate: 16
- project_concept_candidate: 22
- ai_architecture_candidate: 42
- book_chapter_summary_candidate: 24
- book_page_candidate: 820
- v14_page_candidate: 164

Birinchi olti toifa jami 957; V14 sahifa yozuvlari 164. Manifest approval_policy barcha yozuvlarni candidate_not_authoritative deb belgilaydi.

Manifestdagi source/limitation qaydlari:
- 25 bobli kitobning PDF sahifalari 5–331 (24 bob) 820 segmentga ajratilgan; 25-bobdagi shaxsiy muallif biografiyasi ommaviy KBga kiritilmagan.
- V14 164 sahifa bo‘yicha matn sahifa darajasida import qilingan, lekin diagramma, vizual munosabat va murakkab jadvallar to‘liq tekshirilmagan.
- V14 sahifalaridagi muallif/profil mazmuni uchun alohida author-only panel yo‘qligi manifest privacy_scope qismida ochiq qayd etilgan.
- Barcha 957 V4 yozuv candidate maqomida; hech biri authoritative/approved emas.

## 3. Kotlin retrieval bilan bog‘liq scope dalili

Fayl: app/src/main/java/uz/finzanjir/mobile/FinzanjirKnowledgeBase.kt  
Branch: finzanjir-android-v1  
Blob SHA: 1f49c0752412afdd9a075001c336dd214c0af7b0

Record modeli quyidagi maydonlarni o‘qiydi: id, text, approval, source_id, source_version, source_section, source_path, record_type.

Record modelida alohida domain, privacy_scope, access_scope, author_attestation yoki independent_review maydonlari yo‘q. load() yaroqli barcha JSON yozuvlarini umumiy ro‘yxatga yuklaydi; umumiy search yo‘li shu ro‘yxatni ballaydi. Bu kod darajasida private/archive/domain qatlamlarini mustaqil retrieval filtri bilan ajratish mavjudligini ko‘rsatmaydi.

Bu statik kod tekshiruvi; real APK runtime testi emas.

## 4. ZIP-1 manba birliklari va crosswalkning dalil chegarasi

ZIP-1 manifesti 20 ta original elementni qayd etadi: 14 hujjat va 6 PNG. 14 hujjat bo‘yicha oldingi auditda 1,216 birlik sanalgan:
- DOCX paragraf/jadval qatorlari;
- PDF sahifalari;
- PPTX slaydlari.

Mavjud ZIP1_ANDROID_FULL_CROSSWALK_UZ.md hujjati bu 1,216 birlikni Android 1,121 yozuvi bilan item-by-item bog‘lamaydi. Undagi 447 yuqori, 524 qisman va 221 moslik topilmagan natijalari V317 active index (4,671 yozuv) uchun aggregate lexical comparison ekanligi hujjatning o‘zida aniqlashtirilgan.

Shu sababli:
- 1,216 → 4,671 taqqoslashni Android import isboti sifatida ishlatib bo‘lmaydi;
- 1,121 Android yozuvi borligi 1,216 source birlik to‘liq ko‘chirilganini anglatmaydi;
- 6 PNG uchun sahifa/slayd/asset darajasidagi vizual crosswalk alohida ochiq qoladi;
- 164 V14 page record mavjudligi diagramma, jadval va rasm semantikasi saqlanganini isbotlamaydi.

## 5. Keyingi zarur audit ishlari

1. ZIP-1 original 14 hujjatning har bir birligini alohida source locator bilan Android 1,121 recordiga bog‘lash.
2. Har bir moslik uchun exact/partial/missing/conflict/near-duplicate/archive-only/future/restricted_review holatini belgilash.
3. 6 PNGni vizual mazmun, fayl hash va ehtimoliy takrorlar bo‘yicha tekshirish.
4. V14 diagramma/jadval sahifalarini vizual ko‘rib chiqish.
5. Muallif-only/private va tarixiy mazmunning qidiruvdan ajratilishini alohida tasdiqlash.
6. ZIP-2 source archive va active indexni xuddi shu item-level darajada Android korpusi bilan bog‘lash.
7. Barcha manbalar tugagach duplicate/conflict register va source-preserving merge ledger tayyorlash.

## 6. O‘zgarmas qaror

- Android, V3, V4 va main branchlariga yozuv kiritilmadi.
- Kotlin, JSON asset, manifest va APK o‘zgartirilmadi.
- Hech qanday bilim yozuvi import, delete, merge yoki qisqartirish qilinmadi.
- BM25/Qwen yoki tashqi katta model qo‘shilmadi.
- Bank karta/tranzaksiyasini avtomatik bloklash taklifi kiritilmadi.
- SINBAD/ATMOS faol FINZANJIR KBga qo‘shilmadi.
- Build va qurilma sinovi bajarilmadi.

**Xulosa:** Android korpusining manifest sonlari va Kotlin retrieval yo‘li qayta tasdiqlandi. ZIP-1 → Android item-by-item crosswalk hali bajarilmagan; shu sababli integratsiya darvozasi yopiq qoladi.
