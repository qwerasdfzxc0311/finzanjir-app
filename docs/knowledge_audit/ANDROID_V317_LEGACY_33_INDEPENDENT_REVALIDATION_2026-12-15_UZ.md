# FINZANJIR — Android V317 legacy 33 yozuvini mustaqil qayta tekshirish

**Sana:** 2026-12-15  
**Audit branch:** `finzanjir-knowledge-audit-2026-11`  
**Asos branch:** `finzanjir-android-v1`  
**Tekshiruv turi:** Android asos branchidagi raw JSONni qayta yuklash, parse qilish va 33 legacy yozuv metadata'sini item-level agregat tekshirish.  
**Maqom:** qayta tekshiruv dalili; ZIP-2 original manbasiga yakuniy crosswalk emas.

## 1. Tekshirilgan Git obyekti

- Repository: `qwerasdfzxc0311/finzanjir-app`
- Fayl: `app/src/main/assets/finzanjir_knowledge.json`
- Branch: `finzanjir-android-v1`
- Git blob SHA: `fc57872f98b33ecec0d182e58354f63ee9d4b7c1`
- Yuklangan UTF-8 matn hajmi: 2,158,346 belgi.
- JSON parse: muvaffaqiyatli.
- Umumiy yozuvlar: 1,121.

Git blob SHA Git obyekt identifikatoridir; u ZIP-2 arxivi yoki uning ichki original faylining SHA-256 qiymati emas.

## 2. 33 ta V317 legacy yozuv bo‘yicha qayta hisob

Filtr: `source_package = FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip`.

| Tekshiruv | Qayta hisoblangan natija |
|---|---:|
| Legacy yozuv | 33 |
| Noyob ID | 33 |
| Takrorlangan ID | 0 |
| NFKC + lowercase + whitespace normalizatsiyasidan keyingi exact text duplicate | 0 guruh |
| `record_type=legacy_candidate` | 33 |
| `approval=candidate_not_authoritative` | 33 |
| `record_status=candidate_not_authoritative` | 33 |

Ushbu qayta hisob oldingi 2026-11-24 auditidagi sonlarni tasdiqlaydi. U ZIP-2 original source archive'dagi recordlar sonini qayta tasdiqlamaydi.

## 3. Maydonlarning haqiqiy mavjudligi

| Maydon | Bor | Yo‘q |
|---|---:|---:|
| `id` | 33 | 0 |
| `text` | 33 | 0 |
| `language` | 33 | 0 |
| `source_id` | 33 | 0 |
| `source_package` | 33 | 0 |
| `source_path` | 33 | 0 |
| `source_version` | 33 | 0 |
| `source_section` | 33 | 0 |
| `source_page` | 0 | 33 |
| `domain` | 0 | 33 |
| `authority` | 0 | 33 |
| `privacy_scope` | 0 | 33 |
| `access_scope` | 0 | 33 |
| `author_attestation` | 0 | 33 |
| `independent_review` | 0 | 33 |
| `source_status` | 0 | 33 |

33 yozuvdagi umumiy metadata qiymatlari:
- `source_id = SRC-V317-LEGACY-KB`
- `source_path = finzanjir_v3/knowledge_uz.json`
- `source_version = V317 legacy index; original per-record version not preserved`
- `source_section = Original section/page not preserved in the imported v3 JSON record`
- `language = uz`

Demak, `source_version` va `source_section` maydonlari mavjud bo‘lsa ham, ular individual original versiya yoki sahifa/paragraf lokatorini bermaydi. Buni to‘liq provenance deb hisoblab bo‘lmaydi.

## 4. Mazmun va qatlam bo‘yicha qaror

33 yozuvning matni oldingi audit hujjatida to‘liq item-by-item keltirilgan. Ushbu seansda matnlar o‘zgartirilmadi va qayta yozilmadi.

Hozircha:
- ularni ZIP-2 source archive ichidagi aniq original IDlarga bog‘lash mumkin emas;
- 188 ta V317 FINZANJIR-domain yozuvlari bilan item-by-item bog‘lanish tasdiqlanmagan;
- `domain`, `privacy_scope`, `access_scope`, `author_attestation` va `independent_review` yo‘qligi sababli ularni ommaviy faol KBga ruxsat etilgan deb taxmin qilish mumkin emas;
- 7 ta oldingi auditda qayd etilgan near-duplicate ko‘rik guruhlari exact duplicate sifatida birlashtirilmaydi;
- test savollari yoki test yozuvlari ushbu 33 yozuvga qo‘shilmadi.

## 5. Keyingi zarur dalillar

1. ZIP-2 original arxiv baytlari va SHA-256.
2. Original arxiv ichidagi `finzanjir_v3/knowledge_uz.json` yoki manba IDlarni saqlagan mos fayl.
3. Har bir 33 Android ID uchun original V317 record ID va original source locator.
4. 188 FINZANJIR-domain yozuvlarining original ID ro‘yxati bilan item-by-item taqqoslash.
5. Har bir yozuvning til, approval, author attestation, independent review va privacy/access scope dalillari.
6. Near-duplicate va contradiction guruhlarini inson ko‘rigi.

## 6. O‘zgartirilmagan narsalar

- Android Kotlin, JSON asset, manifest va APK o‘zgartirilmadi.
- Android, V3, V4 va main branchlariga yozuv kiritilmadi.
- Hech bir yozuv o‘chirilmadi, qisqartirilmadi yoki merge qilinmadi.
- BM25/Qwen/tashqi katta model qo‘shilmadi.
- Bank karta yoki tranzaksiyasini avtomatik bloklash taklif qilinmadi.
- SINBAD/ATMOS faol FINZANJIR KBga qo‘shilmadi.
- Build, install yoki runtime test bajarilmadi.

**Yakuniy xulosa:** Android branchdagi 33 legacy yozuvning count, ID unikalligi, exact text duplicate holati va metadata maydonlari raw JSONdan qayta tekshirildi. ZIP-2 original manba lineage'i va privacy/authority metadata'si hanuz yetarli emas. Integratsiya darvozasi yopiq.
