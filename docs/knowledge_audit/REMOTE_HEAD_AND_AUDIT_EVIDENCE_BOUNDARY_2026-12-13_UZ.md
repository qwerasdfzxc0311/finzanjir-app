# FINZANJIR — remote HEAD va audit hisobotlari dalil chegarasi (2026-12-13)

## Tekshiruv chegarasi
Repository: `qwerasdfzxc0311/finzanjir-app`
Ishchi branch: `finzanjir-knowledge-audit-2026-11`
Asos Android branch: `finzanjir-android-v1`

Ushbu qayd GitHub remote API orqali branchlar, compare natijasi va mavjud audit hujjatlarini bevosita qayta o‘qish asosida tuzildi. ZIP-1/ZIP-2 original arxiv baytlari bu seansda qayta olinmadi.

## 1. Remote branch holati — bevosita tasdiqlangan
GitHub branches endpoint qaytargan qiymatlar:
- Audit branch HEAD: `c0fb8996c214dcc496dbee010acd34103b5653be`.
- Android branch HEAD: `f38e0b7253c915e50f84ffe1053a9e40aec12733`.
- Ikkala branch uchun `protected=false`.
- Compare natijasi: `status=ahead`, `ahead_by=60`, `behind_by=0`.
- Merge-base: Android HEAD `f38e0b7253c915e50f84ffe1053a9e40aec12733`.
- Compare ro‘yxatida 33 ta farqli fayl; barchasi `docs/knowledge_audit/` ostida. Android ilova kodi va assetlari branchlararo diffda yo‘q.

## 2. Oldingi qaydlardagi tafovut
`CROSSWALK_SCOPE_CORRECTION_AND_SOURCE_AVAILABILITY_2026-12-12_UZ.md` ichida `ahead_by=59` deb yozilgan. Joriy remote compare 60 qaytardi. Shu sababli 59 qiymati tarixiy snapshot sifatida qaraladi; bugungi branch holati sifatida ishlatilmaydi.

Suhbatdagi oldingi javoblarda 2026-12-10 dan keyingi ayrim commit SHA'lari keltirilgan edi. Joriy remote branch HEAD `c0fb8996...` bo‘lib, compare ro‘yxatida 2026-12-11 provenance/privacy va 2026-12-12 crosswalk hujjatlari mavjud, ammo 2026-12-13 gacha aytilgan keyingi commitlar remote HEAD sifatida tasdiqlanmadi. Shu sababli ular bajarilgan ish dalili sifatida ishlatilmaydi. Bu audit qaydi faqat GitHub'da hozir tekshirilgan holatni authoritative deb oladi.

## 3. Mavjud crosswalk hujjatlaridan qayta tasdiqlangan cheklovlar
- `ZIP1_SOURCE_MANIFEST_SHA256_UZ.md` 20 ta ichki obyekt (14 hujjat, 6 PNG) uchun per-file bayt hajmi va SHA-256 ro‘yxatini beradi. ZIP arxivining o‘z SHA-256 qiymati bu jadvalda yo‘q.
- `ZIP1_ANDROID_FULL_CROSSWALK_UZ.md` sarlavhasidagi “ANDROID” nomi tarixiy xato ekanini ochiq aytadi: 1,216 source unit 4,671 yozuvli V317 active index bilan leksik solishtirilgan. Bu Androiddagi 1,121 yozuvga item-by-item crosswalk emas.
- Shu hujjat 17 PPTX slaydi va 6 PNG uchun alohida vizual/source-record qamrovi yo‘qligini qayd etadi.
- `README_UZ.md` ZIP-2 uchun 7,053 source record, 4,671 active index, 2,000 test/regression material, 515 general encyclopedia yozuvi va metadata bo‘shliqlarini oldingi audit deklaratsiyasi sifatida qayd etadi. Bu raqamlar original ZIP-2 baytlari ushbu seansda qayta tekshirildi degani emas.
- `CROSSWALK_SCOPE_CORRECTION_AND_SOURCE_AVAILABILITY_2026-12-12_UZ.md` ZIP-1/ZIP-2 original arxivlari qayta olinmaganini bildiradi.

## 4. Keyingi ish uchun ishonchli bazaviy holat
1. Remote HEAD va compare natijasini har seansda yangidan tekshirish.
2. ZIP-1/ZIP-2 original arxivlari mavjud bo‘lmaguncha yangi checksum yoki to‘liq extraction da’vo qilmaslik.
3. ZIP-1 source unit → Android 1,121 record mappingni V317 4,671 index taqqoslashidan alohida yuritish.
4. ZIP-2 source record → active index → Android record zanjirini item-by-item tuzish.
5. Til, approval, author_attestation, independent_review, privacy_scope, source version va to‘liq source locatorlarni yo‘qotmaslik.
6. Exact duplicate canonical lineage barcha original ID/provenance bilan bog‘lanmaguncha merge qilmaslik; near-duplicate va conflictni inson ko‘rigisiz o‘chirmaslik.
7. Test materiallari, general encyclopedia, author-only/private, historical/archive va FINZANJIR domain qatlamlarini ajratish.
8. Merge ledger va barcha crosswalklar tugamaguncha Android kod/asset/manifestga tegmaslik. Keyinchalik ham foydalanuvchining aniq tasdig‘isiz integratsiya qilmaslik.

## Yakuniy qaror
Bugun faqat audit branchiga ushbu dalil-chegarasi qaydi qo‘shildi. Android/V3/V4/main branchlari, Kotlin kodi, knowledge JSON, manifest va APK o‘zgartirilmadi. Build, qurilma, bank yoki production sinovi bajarilmadi. BM25/Qwen/tashqi katta model qo‘shilmadi; karta yoki tranzaksiyani avtomatik bloklash taklif qilinmadi; SINBAD/ATMOS faol FINZANJIR KBga kiritilmadi.

**Integratsiya darvozasi yopiq.**
