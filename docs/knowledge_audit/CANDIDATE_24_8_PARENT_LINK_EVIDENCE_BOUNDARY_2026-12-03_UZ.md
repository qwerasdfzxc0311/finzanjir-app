# FINZANJIR — 24.8 parent-link anomaly: evidence boundary recheck

**Sana:** 2026-12-03  
**Repository:** qwerasdfzxc0311/finzanjir-app  
**Branch:** finzanjir-knowledge-audit-2026-11  
**Maqom:** audit addendum; no source or runtime changes

## 1. Bugungi tekshiruv

Avvalgi `CANDIDATE_24_5_TO_24_9_DUPLICATE_SCHEMA_CROSSWALK_2026-12-02_UZ.md` hujjatidagi 24.8 datasetining 65 ta yozuvi uchun qayd etilgan umumiy parent ID anomaliyasiga qo‘shimcha, mustaqil inventar dalili qidirildi.

GitHub branch taqqoslash qayta bajarildi:
- base: `finzanjir-android-v1`
- head: `finzanjir-knowledge-audit-2026-11`
- natija: audit branch 50 commit oldinda, 0 commit ortda;
- merge-base Android baseline: `f38e0b7253c915e50f84ffe1053a9e40aec12733`;
- branchlararo farqdagi 24 faylning barchasi `docs/knowledge_audit/` ichida.

Avvalgi 24.5–24.9 audit hujjati qayta o‘qildi. Uning blob SHA: `b4eff567c8ecb338932a8dbc1172d4110e081232`.

## 2. Mustaqil inventar dalili

Library'dagi `FINZANJIR_1641_EMPTY_TEXT_AUDIT.csv` fayli o‘qildi:
- Library file ID: `libfile_0b9bff7530e48191bd769b47f6c002f8`
- hajmi: 239,579 bayt;
- ko‘rinadigan jadval ustunlari: `index,id,domain,concept,status,layer,source_file,structure,has_evidence,has_semantic_key`.

CSV 24.8 yozuvlarining original ID, domain, concept va source_file mappingini ko‘rsatadi. Masalan:
- `SRC248-2403adc569965104` — chemistry / atomic_structure;
- `SRC248-4b45c55e6d295b00` — chemistry / chemical_bonding;
- `SRC248-bbbe1893a9e3dcee` — biology / cell_structure;
- `SRC248-d14deb88dab163b9` — medicine / health_system;
- `SRC248-b6390e89719b90cb` — astronomy / solar_system.

CSV ichida `parent_id` yoki `parent_record_id` ustuni yo‘q. Shuning uchun bu fayl domain/ID tasnifini mustaqil qo‘llab-quvvatlaydi, lekin 65 ta child yozuvning parent pointer qiymatini mustaqil tasdiqlamaydi.

## 3. Oldingi parent anomaly qaydining dalil chegarasi

Oldingi auditda 65/65 yozuvning parent qiymati `R245-7122128233401c69` deb qayd etilgan; ushbu ID CSVda 24.5 physics / motion yozuvi sifatida mavjud.

Bugungi qo‘shimcha tekshiruv quyidagini aniqlaydi:
- parent IDning 24.5 physics/motion yozuvi ekanligi CSV bilan tasdiqlanadi;
- 24.8 child yozuvlarning domainlari CSV bilan tasdiqlanadi;
- lekin CSV parent aloqasini saqlamagani sababli 65 ta parent pointer CSV orqali qayta tasdiqlanmadi.

Shu sababli anomaly **candidate JSON bo‘yicha oldingi parse natijasida qayd etilgan, ammo mustaqil inventory CSV bilan parent-link darajasida corroboratsiya qilinmagan** deb yuritiladi. Bu xulosa avvalgi tekshiruvni bekor qilmaydi, lekin dalil kuchini aniq chegaralaydi.

## 4. Keyingi majburiy tekshiruv

1. 24.8 original ZIP yoki `knowledge/domain_deepening_24_8.json` baytlarini qayta olish.
2. Original JSON uchun SHA-256 hisoblash va arxiv ichidagi pathni qayd etish.
3. 65 child yozuvning har biri uchun `id`, `domain`, `concept`, parent pointer va source refsni bevosita JSONdan chiqarish.
4. Parent targetning mavjudligi va semantik mosligini alohida tekshirish.
5. 24.8 validation faylidagi tekshiruvlar bilan raw record natijalarini solishtirish.
6. Natijani original ID/provenance saqlangan holda human-review reyestriga kiritish.

Parent IDlarni avtomatik almashtirish, recordlarni o‘chirish yoki birlashtirish taqiqlangan.

## 5. O‘zgarmas chegaralar

- ZIP-1 va ZIP-2 original arxivlari o‘rniga 24.5–24.9 candidate paketlari qabul qilinmaydi.
- Android Kotlin kodi, JSON assetlari, manifest va APK o‘zgartirilmaydi.
- Android/V3/V4/main branchlariga yozilmaydi.
- Test promptlari bilimga qo‘shilmaydi.
- General encyclopedia, author-only/private, historical/archive va FINZANJIR-domain qatlamlari ajratilgan holda qoladi.
- BM25, Qwen yoki tashqi katta model APKga qo‘shilmaydi.
- Bank karta/tranzaksiyasini avtomatik bloklash taklif qilinmaydi; bank vakolati va hamkorlik chegaralari saqlanadi.
- SINBAD/ATMOS faol FINZANJIR KBga qo‘shilmaydi.

**Yakuniy qaror:** 24.8 parent-link masalasi ochiq va inson ko‘rigini talab qiladi. Bugungi tekshiruv faqat mustaqil CSV inventarining dalil chegarasini aniqladi. Integratsiyaga ruxsat yo‘q.
