# FINZANJIR — 16 qatlam katalogi va ommaviy KB retrieval chegarasi qayta tekshiruvi

**Sana:** 2026-12-17  
**Repository:** qwerasdfzxc0311/finzanjir-app  
**Audit branch:** finzanjir-knowledge-audit-2026-11  
**Android baseline:** finzanjir-android-v1  
**Maqom:** GitHub remote + statik manifest/Kotlin/README audit; original ZIP baytlari va qurilma runtime sinovi emas.

## 1. Remote branch va audit tarixini tekshirish

GitHub compare bevosita qayta bajarildi:

- Android base: `f38e0b7253c915e50f84ffe1053a9e40aec12733`
- Audit head (seans boshida): `45b941f69e5dd4b261e6ae3cd5d36ad719b7ce8a`
- Compare: `ahead_by=64`, `behind_by=0`, status `ahead`.
- Compare fayllari: 38; barchasi `docs/knowledge_audit/` ichida.
- `app/`, Kotlin va Android assetlari bo‘yicha audit branchda o‘zgarish yo‘q.
- Branchlar ro‘yxatida audit va Android branch `protected=false`; V3/V4/main ham alohida branchlar bo‘lib qolgan.

Audit papkasidagi 16 qatlam gap-matrix, 16 qatlam crosswalk va ZIP-1 readiness qaydlari qayta o‘qildi. Ushbu yangi fayl mavjud emasligi tekshirildi; takroriy hisobot emas.

## 2. Android 16 qatlam katalogi — faqat katalog mosligi

Oldingi item-level auditga ko‘ra Android JSONda `V4-L01`…`V4-L16` bo‘lgan 16 `layer_catalog_candidate` yozuvi bor; V4 katalog Markdown jadvalidagi ID va nomlar bilan 16/16 mos.

Har bir yozuvda qayd etilgan:
- `approval=candidate_not_authoritative`
- `language=uz`
- `source_id=SRC-V4-LAYER-CATALOG`
- `source_path=finzanjir_v4/LAYER_CATALOG_SOURCE_UZ.md`
- source version va Lxx section locator.

Lekin 16/16 yozuvda `source_page`, `author_attestation`, `independent_review` maydonlari yo‘q. Katalog fayli talab/taklifni tavsiflaydi, implementatsiya yoki ekspert tasdig‘i emas.

**Crosswalk chegarasi:** bu 16 qatlam nomi va katalog qatorining V4 Markdown bilan mosligi. ZIP-1 ichidagi 305 paragraf, 3 jadval, 24 jadval qatori bo‘lgan chuqur tushuntirish DOCX yoki 4 sahifali talab/test PDF bilan item-by-item moslik emas.

## 3. Public KB va retrieval kodining bevosita tekshiruvi

Android branchdagi `app/src/main/assets/knowledge_manifest.json` blob `a946e6292d4b1bd65b570b414a70694107f5e2c1` qayta o‘qildi:

- `record_count=1121`; record type yig‘indisi ham 1121.
- Barcha yozuvlar `candidate_not_authoritative`.
- `privacy_scope.public_kb` V14 sahifalaridagi author/project-history materiallari ommaviy KBga kirganini va author-only panel yo‘qligini bildiradi.
- `user_queries` bo‘yicha loyiha KBda savollar saqlanmasligi qayd etilgan.
- `external_provider` Google Gemini ishlatilganda savol va tanlangan snippetlar tashqi providerga uzatilishini, `store=false` esa Interaction saqlashni o‘chirishga qaratilganini bildiradi; bu providerning barcha processing/logging amaliyotlarini yo‘q qiladi degani emas.

Android branchdagi `FinzanjirKnowledgeBase.kt` to‘liq qayta o‘qildi:

- `Record` faqat id, text, approval, sourceId, sourceVersion, sourceSection, sourcePath, recordType maydonlarini oladi.
- `language`, `author_attestation`, `independent_review`, `privacy_scope`, `access_scope` maydonlari modelda yo‘q.
- `load()` assetdagi yaroqli barcha JSON yozuvlarini umumiy `rows` ro‘yxatiga yuklaydi.
- Umumiy query ranking shu ro‘yxat ustida ishlaydi; privacy/access/domain layer bo‘yicha retrieval filter ko‘rinmadi.
- Javob source lines approvalni ko‘rsatadi, ammo author attestation va independent review alohida ko‘rsatilmaydi.
- `confidence` nomi token overlap balli chegarasidan chiqariladi; bu statistik kalibrlangan ishonch yoki ekspert tasdig‘i emas.

README-ANDROID-UZ ham barcha knowledge-search natijalari tashrif buyuruvchilarga ochiqligini va muallif-only panel yo‘qligini qayd etadi.

## 4. Mutaxassislar namoyishi uchun to‘g‘ri yorliqlash

Hozir dalil bilan aytish mumkin:
- Android prototip 16 qatlam katalogini va statik izohlarini ko‘rsatadi.
- 16 qatlam yozuvi candidate katalog materialidir.
- Bilim qidiruvi manba metama’lumotlarini ko‘rsatadi; bu original manbaning to‘liq matni yoki mustaqil tasdig‘i emas.
- Public retrieval scope ichida author/project-history materiallari borligi manifestda e’lon qilingan.
- Kod darajasida privacy/access scope filtrining ko‘rinmasligi qayd etildi; bu statik audit, APK runtime leakage testi emas.

Hozir dalil bilan aytib bo‘lmaydi:
- 16 qatlamning barchasi real ishlaydigan mustaqil modul;
- author-only/private materiallar runtime’da xavfsiz ajratilgan;
- 16 qatlam DOCX/PDF to‘liq import qilingan;
- original ZIP-1/ZIP-2 checksum va mazmuni bugun qayta tekshirilgan;
- bank/production integratsiyasi yoki real Human Review workflow ishlaydi.

## 5. Keyingi ishlar

1. ZIP-1 va ZIP-2 original fayllari yoki aniq Library IDlarini olish.
2. 16 qatlam DOCX/PDF uchun paragraf, jadval qatori, sahifa, REQ/TEST lokatorlarini item-by-item crosswalk qilish.
3. Har bir Android recordga language, author_attestation, independent_review, privacy/access scope va typed source locator mosligini qayd etish.
4. Public, author-only/private, historical/archive, general encyclopedia va FINZANJIR domain qatlamlari uchun yozuv darajasidagi access matrix tayyorlash.
5. Exact duplicate lineage, near-duplicate va conflict reyestrini inson review holati bilan yakunlash.
6. Original mazmun kamaymaganini checksum + locator + full-text preservation dalili bilan ko‘rsatadigan merge ledger tayyorlash.

## 6. O‘zgarmas qaror

- Android, V3, V4 va main branchlariga yozuv kiritilmadi.
- Kotlin, JSON asset, manifest va APK o‘zgartirilmadi.
- Hech qanday knowledge record import, delete, shorten yoki merge qilinmadi.
- Test savollari faol bilimga qo‘shilmadi.
- BM25/Qwen/tashqi katta model qo‘shilmadi.
- Bank karta/tranzaksiyasini avtomatik bloklash taklif qilinmadi; bank qaror vakolati saqlandi.
- SINBAD/ATMOS faol FINZANJIR KBga qo‘shilmadi.
- Build, device runtime yoki bank sandbox sinovi bajarilmadi.

**Qaror: integratsiya darvozasi yopiq.** Ushbu audit 16 qatlam katalogining nom mosligini va public KB retrieval governance riskini aniqlashtiradi; source archive to‘liq olingani yoki mazmun yo‘qolmaganini isbotlamaydi.
