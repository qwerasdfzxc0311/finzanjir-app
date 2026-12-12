# FINZANJIR — crosswalk doirasi va manba mavjudligi qayta tekshiruvi (2026-12-12)

## Tekshiruv chegarasi
Repository: `qwerasdfzxc0311/finzanjir-app`
Ishchi branch: `finzanjir-knowledge-audit-2026-11`
Asos Android branch: `finzanjir-android-v1`

Bu seansda mavjud audit hujjatlari branchdan bevosita qayta o'qildi. Original ZIP baytlari ushbu seansda topilmadi yoki qayta olinmadi; shu sababli yangi checksum, arxiv tarkibi yoki to'liq extraction da'vosi qilinmaydi.

## 1. Branch holati
GitHub compare endpoint:
- base: `finzanjir-android-v1`
- head: `finzanjir-knowledge-audit-2026-11`
- status: `ahead`
- ahead_by: 59
- behind_by: 0
- merge-base: `f38e0b7253c915e50f84ffe1053a9e40aec12733`

Compare ro'yxatida 33 ta farqli fayl bor; ularning barchasi `docs/knowledge_audit/` ichida. Android kodi/assets/manifestida branchlararo farq ko'rsatilmagan. Bu faqat joriy compare natijasi; build yoki runtime sinovi emas.

GitHub branch qidiruvi ishchi branch mavjudligini tasdiqladi. Joriy branch protection holati ushbu seansda olinmadi; oldingi protection natijasini bugungi holat sifatida takrorlamaymiz.

## 2. Oldingi audit dalillarini to'g'ri talqin qilish
- `ZIP1_SOURCE_MANIFEST_SHA256_UZ.md` ZIP-1 deb nomlangan 20 element (14 hujjat + 6 PNG) uchun alohida ichki fayl hajmi va SHA-256 qiymatlarini qayd etadi.
- Ushbu manifest ZIP-1 arxivining o'z SHA-256 qiymatini bermaydi va bugun original arxiv baytlarini qayta tekshirish imkonini bermadi.
- `ZIP1_ANDROID_FULL_CROSSWALK_UZ.md` hujjatining o'zida sarlavhadagi “ANDROID” tarixiy nomlash xatosi ekani yozilgan: 1,216 source unit 4,671 yozuvli V317 active index bilan leksik solishtirilgan.
- Demak, 447 high + 524 partial + 221 no lexical evidence natijalari ZIP-1 → V317 aggregate lexical comparison; ular ZIP-1 → Android 1,121 record item-by-item crosswalk emas.
- `README_UZ.md` ZIP-2 uchun 7,053 source archive record, 4,671 active index record, 2,000 test/regression material, 515 general-encyclopedia yozuvi va metadata bo'shliqlarini qayd etadi. Bu deklaratsiyalar ZIP-2 original baytlarini bugun qayta tekshirish bilan teng emas.
- `SOURCE_CROSSWALK_DRAFT_UZ.md` Android uchun bir qator manbalarda “partial”, “import evidence not found” yoki “future” maqomini saqlaydi.

## 3. Original ZIP mavjudligi
Library'da aniq nomlar bo'yicha title-only qidiruv:
- `Finzanjir konsepsiyasi va qoshimcha malumotlar hujjatlar (1).zip`
- `FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip`
- `FINZANJIR_BILIM_AUDIT_BATCH_2026-11-09.zip`

Ushbu aniq nomlar bo'yicha original arxiv mosligi qaytmadi. Semantik qidiruvda topilgan V-series HTML/TXT va boshqa candidate arxivlar original ZIP-1/ZIP-2 o'rnini bosuvchi deb qabul qilinmadi.

## 4. Hozirgi crosswalk darvozasi
| Yo'nalish | Dalil holati | Hukm |
|---|---|---|
| ZIP-1 ichki 20 element manifesti | Oldingi auditda qayd etilgan per-file SHA va tuzilma | Qayta hash qilinmagan |
| ZIP-1 → V317 1,216 unit | Aggregate lexical comparison mavjud | Item-by-item semantik crosswalk emas |
| ZIP-1 → Android 1,121 record | To'liq mapping ko'rsatilmagan | Ochiq |
| ZIP-2 7,053 → 4,671 | Oldingi audit deklaratsiyasi va aggregate tahlil | Original bytes bilan qayta tasdiqlanmagan |
| 188 FINZANJIR-domain yozuv | Oldingi auditda ajratilgan | Individual authority/privacy review ochiq |
| Duplicate/conflict lineage | Alohida registrlar mavjud | Yakuniy inson ko'rigi va merge ledger ochiq |

## 5. Keyingi aniq ish
1. Original ZIP-1 va ZIP-2 fayllarini Library yoki joriy suhbatga qayta biriktirish orqali olish.
2. Arxivlarning o'z SHA-256 qiymatini hisoblash; ZIP CRC va ichki manifestni tekshirish.
3. ZIP-1ning 20 elementi uchun page/paragraph/table-row/slide/image locator darajasida Android 1,121 yozuviga mapping tuzish.
4. ZIP-2 source record ID → active index ID → Android record ID zanjirini item-by-item tuzish.
5. Til, approval, author_attestation, independent_review, privacy_scope, content_type va source_version maydonlarini har bir itemda saqlash.
6. Exact duplicate lineage'ni barcha original ID/provenance bilan bog'lash; near-duplicate va conflictni inson ko'rigigacha ochiq qoldirish.
7. Test savollarini faol bilim qatlamidan tashqarida saqlash; general encyclopedia, author-only/private, historical/archive va FINZANJIR domain qatlamlarini ajratish.
8. Merge ledger mustaqil tekshirilgach, foydalanuvchiga xavf/reja ko'rsatish va kodga tegishdan oldin aniq tasdiq kutish.

## Yakun
Bugungi seansda faqat audit branchidagi mavjud hujjatlar o'qildi va crosswalk ko'rsatkichlarining doirasi aniqlashtirildi. Android/V3/V4/main branchlari, ishlaydigan kod, knowledge JSON, manifest va APK o'zgartirilmadi. Build, qurilma, bank yoki production sinovi bajarilmadi. Bilim integratsiyasi ruxsat etilmagan.
