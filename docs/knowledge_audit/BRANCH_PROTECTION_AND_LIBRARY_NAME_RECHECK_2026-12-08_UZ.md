# FINZANJIR — branch protection va Library nomlarining qayta tekshiruvi (2026-12-08)

## Maqsad
Oldingi Library inventarizatsiyasini takrorlamasdan, bugungi remote holatda ikkita muhim nazoratni qayta tekshirish:
1. audit va Android branchlarining protection holati;
2. ZIP-1/ZIP-2 uchun avval qayd etilgan aniq nomlardan tashqari muqobil nomlar bor-yo‘qligi.

## 1. GitHub remote branch holati

Repository: `qwerasdfzxc0311/finzanjir-app`

| Ko‘rsatkich | Audit branch | Android branch |
|---|---|---|
| Branch | `finzanjir-knowledge-audit-2026-11` | `finzanjir-android-v1` |
| HEAD | `6594f3af63c58b777b53888030a1fbb1d7de4d21` | `f38e0b7253c915e50f84ffe1053a9e40aec12733` |
| GitHub protection.enabled | false | false |
| Required status checks | off / bo‘sh | off / bo‘sh |

GitHub branch endpointlari ikkala branch uchun ham protection o‘chirilganini qaytardi. Bu branchlar hozir himoyalangan degani emas. Ushbu audit protection sozlamalarini o‘zgartirmaydi; faqat xavfni qayd etadi. Branch protectionni yoqish alohida ruxsat va sozlash qarorini talab qiladi.

## 2. Branchlararo farq

GitHub compare endpointi:
- base: `finzanjir-android-v1`
- head: `finzanjir-knowledge-audit-2026-11`
- ahead_by: 55
- behind_by: 0
- changed files: 29
- audit papkasidan tashqaridagi fayllar: 0

29 ta farqning barchasi `docs/knowledge_audit/` ichida. Android branch HEAD o‘zgarmagan. Bu compare natijasi build yoki runtime test o‘tkazilganini anglatmaydi.

## 3. Library to‘liq inventarizatsiyasi — nom bo‘yicha qo‘shimcha tekshiruv

Library root recursive listing barcha pagination cursorlari tugaguncha bajarildi:
- sahifalar: 3
- elementlar: 276
- listing warnings: 0

Quyidagi nom qismlari bo‘yicha barcha 276 nom tekshirildi: `konseps`, `qo‘shimcha`, `V317`, `semantic gate`, `domain expansion`, `ZIP-1`, `ZIP-2`.

Oldingi hisobotlarda keltirilgan ZIP-1 va ZIP-2ning aynan nomlari ham, ularning aniq nom variantlari ham topilmadi. Mos kelgan yagona nom:
`FINZANJIR_KONSEPSIYA_4_4_BACKUP_DR_BCP_KUCHAYTIRILGAN_V4.docx` — Library metama’lumotida hajmi 0 bayt ko‘rsatilgan. Shu sababli bu faylni ZIP-1 deb qabul qilish yoki mazmunini tekshirilgan deb aytish mumkin emas.

Boshqa nomi o‘xshash FINZANJIR ZIPlar avvalgi auditda alohida candidate yoki tarixiy arxiv deb tasniflangan; ular ZIP-1/ZIP-2 o‘rnini bosmaydi.

## 4. Qaror

- ZIP-1/ZIP-2 topildi deb da’vo qilinmaydi.
- Original ZIP baytlari, checksum, ichki manifest va source-item crosswalk olinmagan.
- Hech qanday candidate yozuv birlashtirilmadi, o‘chirilmadi yoki qisqartirilmadi.
- Android Kotlin, JSON, manifest, APK va asosiy branchlarga tegilmadi.
- Bilim integratsiyasi boshlanmadi.
- BM25/Qwen yoki tashqi katta model qo‘shilmadi.
- Bank karta/tranzaksiyasini avtomatik bloklash mexanizmi taklif qilinmadi.
- SINBAD/ATMOS faol FINZANJIR KBga qo‘shilmadi.

## 5. Keyingi vazifalar

1. ZIP-1 va ZIP-2ning original fayllarini qayta olish yoki foydalanuvchi taqdim etgan asl manba bilan mosligini isbotlash.
2. ZIP-1dagi har bir hujjat, sahifa, paragraf, jadval, slayd va rasm uchun source locator crosswalk.
3. ZIP-2dagi source record va active index uchun original ID/provenance crosswalk.
4. Exact/near-duplicate va ziddiyatlar reyestrini yakunlash.
5. Mazmun yo‘qolmaganini isbotlovchi merge ledger tayyorlash.
6. Branch protection bo‘yicha alohida qarorni foydalanuvchi bilan kelishish.

**Integratsiya darvozasi yopiq.** Ushbu hujjat faqat audit qaydi; kod yoki bilim bazasiga o‘zgartirish emas.
