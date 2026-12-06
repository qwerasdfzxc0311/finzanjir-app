# FINZANJIR — Library tarixiy V-seriya ZIP arxivi: manba chegarasi

**Sana:** 2026-12-06  
**Repository:** qwerasdfzxc0311/finzanjir-app  
**Audit branch:** finzanjir-knowledge-audit-2026-11  
**Asos branch:** finzanjir-android-v1  
**Audit turi:** Library'dagi mavjud, foydalanuvchi yuklagan ZIP baytlarini inventarizatsiya qilish  
**Maqom:** tarixiy V-seriya arxivi; ZIP-1 yoki ZIP-2 sifatida qabul qilinmaydi.

## 1. Tekshirilgan obyekt

Library fayli: `Finzanjir vlar joylangan.zip`  
Library file ID: `file_00000000e0f4824697c8b0ec291b9b96`  
Hajmi: 16,052,379 bayt  
SHA-256 (materializatsiya qilingan original baytlar):  
`2294f3b54f85258b75efb95059b6d8d100717aec9167906ceefcb507ff83b390`

ZIP integrity tekshiruvi: `unzip -t` — barcha tekshirilgan entrylar OK; CRC xatosi aniqlanmadi.

## 2. Arxiv tarkibi

| Ko‘rsatkich | Natija |
|---|---:|
| Jami entry | 66 |
| HTML | 63 |
| JSON | 3 |
| PDF | 0 |
| DOCX | 0 |
| PPTX | 0 |
| Ichma-ich ZIP | 0 |

Entry nomlari V-seriya tarixiy artefaktlarini ko‘rsatadi: V8/V9/V15/V19, V20–V54 va tegishli test/evaluation HTML hamda JSON fayllari. Arxivning to‘liq entry ro‘yxati ZIP directory ichida mavjud; ushbu audit hujjati ularning matnini nusxalamaydi va arxiv to‘liq ko‘chirildi degani emas.

## 3. ZIP-1/ZIP-2 bilan farqi

Ushbu arxivda ZIP-1 manifestida ko‘rsatilgan quyidagi original hujjat turlari yo‘q: V14 PDF, 16 qatlam DOCX/PDF, AI hujjati PDF, qo‘shimcha amaliy talablar PDF/DOCX, signal DOCX fayllari va 6 PNG. ZIP-1 manifestidagi 20 ta original element (14 hujjat + 6 PNG) bilan bu arxivning 66 entryli tarkibi mos emas.

ZIP-2ning `FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip` deb ko‘rsatilgan asl arxivi ham bu ZIP emas. Bu arxivda V317 source/active-index paketiga tegishli identifikatsiya yoki ZIP-2 original archive hashini tasdiqlovchi dalil olinmadi.

Shu sababli ushbu faylni ZIP-1 yoki ZIP-2 o‘rniga ishlatish, uning V-seriya HTMLlarini ZIP-1 source locatorlari deb belgilash yoki ZIP-2 active KB deb qabul qilish mumkin emas.

## 4. Qatlam va foydalanish qarori

- Tasnif: `historical/archive` candidate.
- Faol FINZANJIR domain KBga avtomatik qo‘shilmaydi.
- Umumiy ensiklopediya, author-only/private va FINZANJIR domain qatlamlari bilan aralashtirilmaydi.
- HTML ichidagi test/evaluation materiallari bilim yozuviga aylantirilmaydi.
- Arxivning mavjudligi undagi har bir versiya ishlagan, to‘liq yoki tasdiqlangan degani emas.
- Hech qanday entry o‘chirilmadi, qisqartirilmadi, canonical yozuvga birlashtirilmadi yoki authoritative deb ko‘tarilmadi.

## 5. Branch va kod xavfsizligi

2026-12-06 GitHub compare:
- base: `finzanjir-android-v1`
- head: `finzanjir-knowledge-audit-2026-11`
- audit branch: 53 commit ahead, 0 behind
- merge base: `f38e0b7253c915e50f84ffe1053a9e40aec12733`
- mavjud 27 branchlararo faylning barchasi `docs/knowledge_audit/` ichida.

Ushbu yugurishda faqat yangi audit hujjati qo‘shiladi. Android/V3/V4/main branchlar, Kotlin, JSON assetlar, manifest va APK o‘zgartirilmaydi. Build yoki qurilma sinovi bajarilmaydi.

## 6. Keyingi ochiq vazifalar

1. ZIP-1ning original arxivini qayta olish yoki aniq Library obyektini topish.
2. ZIP-2ning original arxivini qayta olish yoki aniq Library obyektini topish.
3. ZIP-1dagi 20 elementni original baytlar, SHA-256 va sahifa/paragraf/jadval/slayd/rasm lokatorlari bilan qayta tekshirish.
4. ZIP-2 source record va active indexni original JSON/manifestlar bilan tekshirish.
5. Barcha source itemlar uchun Android item-by-item crosswalk, duplicate/conflict register va source-preserving merge ledger tayyorlash.

**Yakuniy qaror: integratsiya darvozasi yopiq.** Ushbu 66-entry V-seriya arxivi tarixiy material sifatida ajratildi; u ZIP-1 yoki ZIP-2 emas va ularning o‘rnini bosmaydi.
