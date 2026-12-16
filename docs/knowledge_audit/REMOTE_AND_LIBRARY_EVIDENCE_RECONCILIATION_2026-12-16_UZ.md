# FINZANJIR — 2026-12-16 branch va source-evidence reconciliation

**Repository:** qwerasdfzxc0311/finzanjir-app  
**Audit branch:** finzanjir-knowledge-audit-2026-11  
**Android baseline:** finzanjir-android-v1  
**Maqom:** remote va Library inventarizatsiyasi; ZIP original mazmuni qayta ochilmagan.

## 1. GitHub remote holati

Tekshiruv vaqti: 2026-12-16.

- Audit branch HEAD: `d9e2a79d915525df1582b2a684aaeeadcd55e62f`.
- Android branch HEAD: `f38e0b7253c915e50f84ffe1053a9e40aec12733`.
- GitHub compare: audit branch 63 commit oldinda, 0 commit ortda.
- Compare natijasidagi 37 ta faylning barchasi `docs/knowledge_audit/` ichida; `app/`, Kotlin va Android assetlari bo‘yicha branchlararo farq ko‘rsatilmagan.
- Audit branch protection o‘chirilgan (`protected=false`, required checks off).

Oxirgi commit `d9e2a79...`ning diffi `ANDROID_V317_LEGACY_33_INDEPENDENT_REVALIDATION_2026-12-15_UZ.md` faylini qo‘shganini tasdiqlaydi. Directory listingda ham shu fayl mavjud. Oldingi sessiyalarda aytilgan, lekin remote HEAD sifatida tasdiqlanmagan SHA’lar joriy holat deb olinmaydi.

## 2. Library inventarizatsiyasi

Library pagination yakunlandi: 3 sahifa, 276 element, 95 ZIP arxivi.

Quyidagi aniq nomlar topilmadi:
- `Finzanjir konsepsiyasi va qoshimcha malumotlar hujjatlar (1).zip`
- `FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip`

Boshqa nomli FINZANJIR ZIP paketlari mavjud, ammo ularning hech biri nomi bilangina ZIP-1 yoki ZIP-2 deb tasdiqlanmaydi. Ular almashtiruvchi manba sifatida qabul qilinmadi. Ushbu inventarizatsiya ZIP ichidagi baytlar yoki checksumlarni tekshirmaydi.

## 3. Crosswalk chegarasini aniqlashtirish

Mavjud `ZIP1_ANDROID_FULL_CROSSWALK_UZ.md` ichidagi 1,216 birlik / 447 yuqori / 524 qisman / 221 moslik topilmagan ko‘rsatkichlari V317 active index (4,671 yozuv) bilan leksik taqqoslashga tegishli. Faylning o‘zida `ANDROID` nomi tarixiy nomlash xatosi ekani qayd etilgan.

Shu sababli ushbu ko‘rsatkichlar Android APKning 1,121 yozuviga item-by-item import dalili emas. ZIP-1 → Android 1,121 yozuv crosswalki hanuz bajarilmagan.

Oldingi extraction auditida qayd etilgan 1,456 candidate JSONL yozuvi ham ZIP-1ning 20 obyektini to‘liq aks ettirmaydi: 1,449 yozuv 13 PDF/DOCX manbasidan, 7 yozuv esa V317 author archive manbasidan kelgan; PPTXning 17 slaydi va 6 PNG uchun alohida yozuvlar yo‘q. Bu tarixiy audit dalilidir, bugungi original ZIP qayta tekshiruvi emas.

## 4. Keyingi ochiq vazifa

Asl ZIP-1 va ZIP-2 baytlari yoki ularning aniq Library file IDlari olinmaguncha:
1. original archive SHA-256 qayta hisoblanmaydi;
2. PDF sahifa, DOCX paragraf/jadval, PPTX slayd va PNG vizual locatorlari qayta tasdiqlanmaydi;
3. ZIP-2 source record → 4,671 active index → Android 1,121 yozuv zanjiri item-by-item tuzilmaydi.

Manba kelgach, avval original archive checksum va ichki fayl manifesti olinadi; keyin har bir item uchun source locator, versiya, til, approval, author_attestation, independent_review va privacy/access scope crosswalk qilinadi.

## 5. O‘zgarmas qaror

- Android, V3, V4 va main branchlariga yozuv kiritilmadi.
- Kotlin, JSON asset, manifest va APK o‘zgartirilmadi.
- Hech qanday bilim yozuvi import, delete, qisqartirish yoki merge qilinmadi.
- Near-duplicate/ziddiyatlar inson ko‘rigisiz hal qilinmadi.
- Test savollari bilim qatlamiga qo‘shilmadi.
- General encyclopedia, author-only/private, historical/archive va FINZANJIR domain qatlamlari aralashtirilmadi.
- BM25/Qwen/tashqi katta model qo‘shilmadi.
- Bankning karta/tranzaksiya qaror vakolati o‘zgartirilmadi.
- SINBAD/ATMOS faol FINZANJIR KBga qo‘shilmadi.
- Build yoki runtime test bajarilmadi.

**Qaror: integratsiya darvozasi yopiq.** Ushbu qayd source archive to‘liq olingani, crosswalk tugagani yoki mazmun yo‘qolmaganini isbotlamaydi.
