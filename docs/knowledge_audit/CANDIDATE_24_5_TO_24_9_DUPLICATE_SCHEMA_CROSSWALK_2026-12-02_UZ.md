# FINZANJIR — 24.5–24.9 candidate korpus: dublikat, schema va parent crosswalk auditi

**Sana:** 2026-12-02  
**Branch:** `finzanjir-knowledge-audit-2026-11`  
**Asos branch:** `finzanjir-android-v1`  
**Maqom:** audit dalili; canonical import yoki merge ruxsati emas.

## 1. Tekshiruv chegarasi

Ushbu tekshiruv Library'da mavjud bo‘lgan uchta candidate ZIPning xom baytlarini ochish va ulardagi JSON yozuvlarini solishtirishga qaratildi:

- `FINZANJIR_24_7_DOMAIN_SOURCE_PERF_CANDIDATE_v2.zip`
- `FINZANJIR_24_8_DOMAIN_DEEPENING_CANDIDATE.zip`
- `FINZANJIR_24_9_DOMAIN_SWEEP_CANDIDATE.zip`

**Bu uch arxiv ZIP-1 yoki ZIP-2 original manbalari emas.** Ular faqat candidate materiallar. Ushbu hisobot ZIP-1/ZIP-2ning to‘liq matni yoki item-by-item crosswalki o‘rnini bosmaydi.

GitHub yozishdan oldin tekshirilgan holat:

- Audit branch: `finzanjir-knowledge-audit-2026-11`.
- Android baseline: `f38e0b7253c915e50f84ffe1053a9e40aec12733`.
- Audit branch: Androiddan **48 commit oldinda / 0 ortda**.
- Branch HEAD `05318d675dda5ec1484d7c61357801691d397e43` bilan aynan bir xil ekanligi compare orqali tasdiqlandi.
- Oldingi 23 ta branchlararo faylning barchasi `docs/knowledge_audit/` ichida.
- Ushbu yangi fayl yo‘li yozishdan oldin 404 qaytardi; oldindan mavjud fayl ustiga yozilmadi.

## 2. Original arxiv checksumlari

| Arxiv | Bayt | SHA-256 | ZIP CRC |
|---|---:|---|---|
| 24.7 | 92,128 | `5be3eee00a06595bfd32e55cf6b27fd59f4bdd8a25f47ea9b754422353c8323d` | Xatosiz |
| 24.8 | 36,056 | `c9fa7cf37193366708e80f6fa49e92a574094ad29ba06f97a6a281cbfe56cb2e` | Xatosiz |
| 24.9 | 89,990 | `11a51c5a9fec81b8562a4662e7af56b869762a758007d5d4eeb3fbb48f7b3ba7` | Xatosiz |

SHA-256 qiymatlari materializatsiya qilingan original Library ZIP baytlari ustida hisoblandi. CRC tekshiruvi ZIP ichki elementlarining buzilmaganini ko‘rsatadi; u manba mazmunining to‘g‘riligini yoki ekspert tasdig‘ini isbotlamaydi.

## 3. Candidate JSON fayllari va package-level exact duplicate

| Dataset | Qayerda joylashgan | Kartalar | JSON SHA-256 |
|---|---|---:|---|
| 24.5 base expansion | 24.7 ZIP ichida `knowledge/real_knowledge_expansion_24_5_candidate.json` | 635 | `6a0de19923e9843cac7b197411cb052bf708186aee7cc803631e983d0d05f8ea` |
| 24.6 bank-finance literacy | 24.7, 24.8, 24.9 ZIP ichida bir xil path | 39 | `da3eaed2aba2e4a136e5a515db835a0c2ef3ade256dedeeae57a2221b8d7b480` |
| 24.7 source enrichment | 24.7 ZIP ichida `knowledge/domain_source_enrichment_24_7.json` | 32 | `e3eb4835d50f36cccd8a1b075486ffca36d1470efb79ee8fceb961d90815c5fc` |
| 24.8 domain deepening | 24.8 va 24.9 ZIP ichida bir xil path | 65 | `596410b3f474afa2252ef784a4ccbef4597ffbc466ef408db1769fe07dd944f1` |
| 24.9 domain sweep | 24.9 ZIP ichida `knowledge/domain_deepening_24_9.json` | 112 | `472a6b714029df603c43c08155b79a6db24b5862806906583bc59aa801ba6ae8` |

Package-level takrorlar:

- 24.6 JSON — uchta ZIP ichida **baytma-bayt aynan bir xil**. Bu 39 ta original cardning uchta arxiv nusxasi; 117 ta mustaqil karta degani emas.
- 24.8 JSON — 24.8 va 24.9 ZIP ichida **baytma-bayt aynan bir xil**. Bu 65 ta original cardning ikki arxiv nusxasi; 130 ta mustaqil karta degani emas.
- Bu Library/ZIP ichidagi takrorlar o‘chirilmagan, arxivlar qayta yozilmagan va original pathlar saqlangan.

## 4. Record ID va exact duplicate natijasi

Takroriy package fayllari bir marta hisoblanganda:

| Dataset | Noyob record |
|---|---:|
| 24.5 | 635 |
| 24.6 | 39 |
| 24.7 | 32 |
| 24.8 | 65 |
| 24.9 | 112 |
| **Jami** | **883** |

Qayta hisob natijasi:

- 883 record ID ichida takrorlangan ID: **0**.
- To‘liq JSON obyekt bo‘yicha exact duplicate guruh: **0**.
- 24.7–24.9 dagi 209 ta deepening/enrichment yozuvining IDlari ham o‘zaro noyob.
- Non-empty `tree.core` matni bo‘yicha exact takror guruh: 24.5, 24.6, 24.7, 24.8 va 24.9 datasetlarida topilmadi.

Bu xulosa faqat yuqoridagi besh JSON datasetga tegishli; ZIP-1/ZIP-2 yoki Androiddagi barcha yozuvlar haqida umumiy xulosa emas.

## 5. Parent ID crosswalk — muhim nomuvofiqlik

### 5.1. 24.7 → 24.5

- 32 ta 24.7 cardning 31 tasida `parent_card_id` bor.
- 31/31 parent ID 24.5 ichida topildi.
- 31/31 holatda parentning `domain` va `concept` qiymati child bilan mos.
- Bitta yozuvda parent ko‘rsatilmagan: `SRC247-090ae26ba2ad425b` — cybersecurity / defense in depth.

Bu bitta null parent avtomatik xato deb belgilanmaydi; root yoki boshqa relation vazifasi inson tomonidan aniqlanishi kerak.

### 5.2. 24.8 → 24.5 — 65/65 parent mapping anomaliyasi

24.8 datasetidagi **65 ta cardning barchasi** quyidagi bitta parent IDga bog‘langan:

`R245-7122128233401c69` — 24.5 dagi **physics / motion** card.

Biroq 24.8 childlar sakkiz xil boshqa domainni qamrab oladi: chemistry, biology, medicine, astronomy, earth_science, geography, history va philosophy. Tekshiruvda 65/65 childning domain/concept jufti parentdagi physics/motion bilan mos kelmadi.

Bu parent relationning noto‘g‘ri yoki placeholder sifatida qayta ishlatilgan bo‘lishi mumkinligini ko‘rsatadi. **Hozircha parent IDlar o‘zgartirilmadi, childlar ko‘chirilmagan va hech qanday yozuv o‘chirilmagan.** Inson ko‘rigi va original ishlab chiqarish konteksti talab qilinadi.

Quyida barcha 65 original child ID va ularning aynan qayd etilgan parent IDsi saqlanadi:

| Original child ID | Domain | Concept | Recorded parent ID |
|---|---|---|---|
| SRC248-2403adc569965104 | chemistry | atomic_structure | R245-7122128233401c69 |
| SRC248-4b45c55e6d295b00 | chemistry | chemical_bonding | R245-7122128233401c69 |
| SRC248-9a5dc307b21aa70d | chemistry | stoichiometry | R245-7122128233401c69 |
| SRC248-3dd268866e598ebb | chemistry | kinetics | R245-7122128233401c69 |
| SRC248-3953bd781ee716fb | chemistry | equilibrium | R245-7122128233401c69 |
| SRC248-fa6da32b3559341f | chemistry | acid_base | R245-7122128233401c69 |
| SRC248-b4e9309f02a220b3 | chemistry | organic_chemistry | R245-7122128233401c69 |
| SRC248-d577be8b7feebc82 | chemistry | energy_thermo | R245-7122128233401c69 |
| SRC248-50ab72340288f5b3 | chemistry | chemistry_calculation | R245-7122128233401c69 |
| SRC248-bbbe1893a9e3dcee | biology | cell_structure | R245-7122128233401c69 |
| SRC248-d0730f1b421e146d | biology | membrane_transport | R245-7122128233401c69 |
| SRC248-59d90969bdb639aa | biology | genetics | R245-7122128233401c69 |
| SRC248-dbbb99fcc32215c6 | biology | evolution | R245-7122128233401c69 |
| SRC248-af537c0436ec439e | biology | ecology | R245-7122128233401c69 |
| SRC248-4d3eaeb9f45bbc8f | biology | photosynthesis | R245-7122128233401c69 |
| SRC248-c533addfde288d77 | biology | cellular_respiration | R245-7122128233401c69 |
| SRC248-747d68bd59dd783c | biology | biology_measurement | R245-7122128233401c69 |
| SRC248-d14deb88dab163b9 | medicine | health_system | R245-7122128233401c69 |
| SRC248-900506925d260b84 | medicine | medicines | R245-7122128233401c69 |
| SRC248-2962b8181403e5f0 | medicine | vaccination | R245-7122128233401c69 |
| SRC248-fb5a5c70eff68617 | medicine | antimicrobial_resistance | R245-7122128233401c69 |
| SRC248-636b25878b73559e | medicine | public_health | R245-7122128233401c69 |
| SRC248-69089826c67fa911 | medicine | diagnosis_boundary | R245-7122128233401c69 |
| SRC248-579126dfb7e59400 | medicine | mental_health_boundary | R245-7122128233401c69 |
| SRC248-6a462566db9b0629 | medicine | medical_evidence | R245-7122128233401c69 |
| SRC248-b6390e89719b90cb | astronomy | solar_system | R245-7122128233401c69 |
| SRC248-87b25c30b6952abb | astronomy | exoplanets | R245-7122128233401c69 |
| SRC248-1b0e27911f688a82 | astronomy | stars | R245-7122128233401c69 |
| SRC248-78e39a1b28751f0b | astronomy | galaxies | R245-7122128233401c69 |
| SRC248-dc07dfb05a55243a | astronomy | gravity_orbits | R245-7122128233401c69 |
| SRC248-4c37e0375252e65e | astronomy | cosmology | R245-7122128233401c69 |
| SRC248-e659ae1a1f8659f5 | astronomy | life_search | R245-7122128233401c69 |
| SRC248-83dafd61d5fd7ff3 | astronomy | astronomy_measurement | R245-7122128233401c69 |
| SRC248-352ded9d329247cd | earth_science | plate_tectonics | R245-7122128233401c69 |
| SRC248-76e384d4c5ec82c9 | earth_science | earthquakes | R245-7122128233401c69 |
| SRC248-9ec4283698a0bb65 | earth_science | volcanoes | R245-7122128233401c69 |
| SRC248-1f090e4c2f252d59 | earth_science | water_cycle | R245-7122128233401c69 |
| SRC248-73250130d18b1025 | earth_science | weather_climate | R245-7122128233401c69 |
| SRC248-022e9ef2949110fa | earth_science | geohazards | R245-7122128233401c69 |
| SRC248-ee638d35316d8944 | earth_science | earth_materials | R245-7122128233401c69 |
| SRC248-7b8f3b18d17540be | earth_science | earth_systems | R245-7122128233401c69 |
| SRC248-c14966d5aa5fae6c | geography | maps | R245-7122128233401c69 |
| SRC248-b5b0922d4483bffb | geography | latitude_longitude | R245-7122128233401c69 |
| SRC248-ec4b156f09a43129 | geography | physical_geography | R245-7122128233401c69 |
| SRC248-f1cb426951d00ba8 | geography | human_geography | R245-7122128233401c69 |
| SRC248-40630b49969e14e2 | geography | gis | R245-7122128233401c69 |
| SRC248-439ffab6224f549a | geography | climate_geography | R245-7122128233401c69 |
| SRC248-edc08f1420bad11b | geography | water_geography | R245-7122128233401c69 |
| SRC248-f5de63d50ed8ddf8 | geography | geographic_reasoning | R245-7122128233401c69 |
| SRC248-fe0030134c19e1e3 | history | historical_periodization | R245-7122128233401c69 |
| SRC248-3d5462679125c1ad | history | primary_secondary_sources | R245-7122128233401c69 |
| SRC248-58ce48ed77fdb3db | history | causation | R245-7122128233401c69 |
| SRC248-21f98fbeff43f861 | history | chronology | R245-7122128233401c69 |
| SRC248-4c1b8705ae6a7016 | history | civilizations | R245-7122128233401c69 |
| SRC248-038eab1f816bce5a | history | empires_and_states | R245-7122128233401c69 |
| SRC248-ce767666a4e53923 | history | industrialization | R245-7122128233401c69 |
| SRC248-6709d64d2454a6e4 | history | central_asia_history | R245-7122128233401c69 |
| SRC248-5df8b9eb9c7fe8cb | philosophy | epistemology | R245-7122128233401c69 |
| SRC248-f968a4a7eb2b3e57 | philosophy | logic | R245-7122128233401c69 |
| SRC248-20dbd28de41782dd | philosophy | ethics | R245-7122128233401c69 |
| SRC248-cc819341a52413ad | philosophy | metaphysics | R245-7122128233401c69 |
| SRC248-ac5fd6d505f60925 | philosophy | philosophy_of_science | R245-7122128233401c69 |
| SRC248-cd4ab693f4702eca | philosophy | epistemic_logic | R245-7122128233401c69 |
| SRC248-06377ebec52657aa | philosophy | phenomenology | R245-7122128233401c69 |
| SRC248-08631335e85b8349 | philosophy | critical_reasoning | R245-7122128233401c69 |

### 5.3. 24.9 ichki parent daraxti

- 14 domain root card: har bir domain uchun bittadan.
- 98 child card: 14 rootga 7 tadan.
- 98/98 child parent IDlari 24.9 ichidagi to‘g‘ri shu-domain root cardga bog‘langan.
- Bu tekshiruvda 24.9 ichki parent-domain nomuvofiqligi topilmadi.

## 6. Near-duplicate va template-overlap tekshiruvi

Yuqori matn o‘xshashligi avtomatik duplicate degani emas. Ayniqsa 24.9 da bir xil shablon turli concept nomlari bilan qayta ishlatilgan.

### 6.1. 24.9

- 98/112 child cardning `tree.core` matni bir xil umumiy shablon: concept nomi almashtirilgan, ammo ta’rifning asosiy qismi umumiy.
- 14/14 root cardda `cause`, `effect`, `counterexample` va `common_misconception` maydonlarida bir xil umumiy domain matnlari qayta ishlatilgan.
- 78/112 cardda `calculation` maydoni bir xil “universal formula emas” mazmunidagi umumiy matn bilan to‘ldirilgan.

Bu 98 yoki 14 ta yozuv exact duplicate degani emas: ID, domain, concept va boshqa maydonlar farq qiladi. Biroq core definition va ayrim izohlar retrieval uchun yetarlicha maxsus emasligi mumkin. Har bir card saqlanadi; mazmun sifati bo‘yicha inson ko‘rigi kerak.

### 6.2. 24.7

Cybersecurity domainidagi quyidagi 8 card bir xil umumiy defensive-scope iboralarini `common_misconception`, `calculation`, `practical_situation` va `evidence` maydonlarida qayta ishlatadi:

- SRC247-eec27da43c334d2e — authentication
- SRC247-5f266567387941ed — authorization
- SRC247-ad5f43d39baf4442 — encryption
- SRC247-d282f293c5794dbc — phishing
- SRC247-f3381954029c43d7 — malware
- SRC247-a6cfb1d464a24e3d — incident response
- SRC247-8e1113c242cf4758 — threat modeling
- SRC247-090ae26ba2ad425b — defense in depth

Bu umumiy xavfsizlik chegarasi foydali bo‘lishi mumkin, lekin har bir concept uchun mustaqil ta’rif va dalil o‘rnini bosmaydi.

### 6.3. Parent bilan bog‘liq ikkita yuqori o‘xshashlik holati

- 24.5 `R245-800e8919118f5149` malware va 24.7 `SRC247-f3381954029c43d7` malware core matnlari 0.931 SequenceMatcher o‘xshashlik ko‘rsatkichiga ega. 24.7 childning parent IDsi aynan 24.5 malware yozuviga mos; bu intended enrichment/version relation bo‘lishi mumkin, duplicate deb birlashtirilmaydi.
- 24.5 `R245-0b5b40560abb006d` map va 24.8 `SRC248-c14966d5aa5fae6c` maps core matnlari 0.929 o‘xshashlik ko‘rsatkichiga ega. Lekin 24.8 maps card parent sifatida physics/motion IDni ko‘rsatadi. Bu 24.8 parent anomaly bilan birga inson ko‘rigiga yuboriladi.

Similarity ko‘rsatkichi faqat avtomatik triage signali; u semantik ekspert qarori emas.

## 7. Schema, provenance va approval bo‘shliqlari

Barcha 883 unique record `status=CANDIDATE` va `provenance.requires_author_review=true`.

Record darajasida quyidagi maydonlar besh datasetning barchasida yo‘q:

| Maydon | Mavjudligi |
|---|---:|
| `approval` | 0/883 |
| `author_attestation` | 0/883 |
| `independent_review` | 0/883 |
| `privacy_scope` | 0/883 |
| `source_locator` | 0/883 |
| `source_version` | 0/883 |
| `language` | 0/883 |

Source reference holati:

| Dataset | Source refs bor | Source refs yo‘q |
|---|---:|---:|
| 24.5 | 136 | 499 |
| 24.6 | 39 | 0 |
| 24.7 | 32 | 0 |
| 24.8 | 65 | 0 |
| 24.9 | 112 | 0 |

URL/source_refs borligi aniq sahifa, paragraf, jadval, slayd yoki manba versiyasi locatori bor degani emas. U mustaqil ekspert tasdig‘i, muallif attestatsiyasi yoki bank tasdig‘i ham emas.

Qo‘shimcha schema kuzatuvlari:

- 24.5 dagi 635 yozuvning 147 tasida `tree.core` yo‘q, lekin ular bo‘sh record emas: 127 ta `DOTA_HERO_LEARNING`, 15 ta `GAME_RECOMMENDATION_CATALOG`, 5 ta boshqa claim-style record. Bu alohida schema; ularni `tree.core`ga taxmin bilan aylantirmaslik kerak.
- 24.5 dagi 8 ta `domain=finzanjir` recordning source_refs ro‘yxati bo‘sh. Ular risk engine, risk score, fraud graph, case management, evidence, explainability, recovery va safe fallback tushunchalarini qamrab oladi. Ular candidate loyiha yozuvlari, lekin source locator va mustaqil review yo‘q; shu sababli canonical/authoritative FINZANJIR qoidasi deb olinmaydi.
- 24.6 dagi 39 bank-finance literacy recordning barchasida source_refs bor, lekin `content_contract` maydoni 39/39 da yo‘q. Ular umumiy moliyaviy savodxonlik candidate qatlamida qoladi; bank vakolati yoki hamkor bank siyosati emas.

## 8. Test savollarini bilimdan ajratish

Besh unique dataset ichidagi `tree.qa` massivlarida jami **3,105 ta savol/prompt** mavjud:

| Dataset | QA prompt |
|---|---:|
| 24.5 | 2,440 |
| 24.6 | 117 |
| 24.7 | 96 |
| 24.8 | 130 |
| 24.9 | 322 |
| **Jami** | **3,105** |

24.9 ZIP ichida qo‘shimcha `tests/regression_24_9.json` fayli bor: 980 ta test case. Fayl ichidagi manifest `total=980, passed=980, failed=0` deb yozadi; bu paketning o‘zidagi qayd. Ushbu audit seansida 980 testni qayta ishga tushirmadim.

**Qaror:** QA promptlar va regression test case’lar test-only material bo‘lib qoladi. Ular faol bilim matniga ko‘chirilmaydi va knowledge cardning authoritative mazmuni sifatida ishlatilmaydi. Original test fayllari ham o‘zgartirilmagan.

## 9. Qatlam bo‘yicha dastlabki tasnif

- 24.5 ning umumiy fan, o‘yin, texnologiya va boshqa kartalari — general encyclopedia/education candidate; Dota va o‘yin kataloglari alohida domain.
- 24.6 — general banking/financial literacy candidate; FINZANJIR bank-operatsion siyosati emas.
- 24.7–24.9 — turli fan/domain deepening candidate; FINZANJIR fraud-domain KBga avtomatik import qilinmaydi.
- 24.5 ichidagi 8 FINZANJIR yozuvi — alohida FINZANJIR-domain candidate; source_refs yo‘qligi sababli source-backed yoki independent-review status berilmaydi.
- Test promptlar — test-only.
- Ushbu uch ZIPdan author-only/private yoki public maqomini belgilash uchun yetarli record-level privacy metadata olinmadi. Privacy scope taxmin bilan to‘ldirilmaydi.

## 10. O‘zgarmas himoyalar va ochiq vazifalar

Bajarilmadi / o‘zgartirilmadi:

- Hech bir record o‘chirilmagan, qisqartirilmagan yoki canonical yozuvga birlashtirilmagan.
- 24.8 parent IDlari tuzatilmagan; 65 ta anomaly inson ko‘rigiga qoldirilgan.
- 24.9 template yozuvlari o‘chirilmagan.
- QA/regression savollari knowledgega qo‘shilmagan.
- Android Kotlin kodi, JSON assetlari, manifest, APK va build konfiguratsiyasi o‘zgartirilmagan.
- Android/V3/V4/main branchlarga commit qilinmagan.
- BM25, Qwen yoki tashqi katta model qo‘shilmagan.
- Bank karta yoki tranzaksiyasini avtomatik bloklash qoidasi taklif qilinmagan.
- SINBAD/ATMOS faol FINZANJIR KBga qo‘shilmagan.

Keyingi majburiy vazifalar:

1. 24.8 dagi 65 parent ID anomaliyasini original ishlab chiqarish konteksti bilan inson ko‘rigidan o‘tkazish.
2. 24.9 dagi 98 template-core child va 14 root kartaning mazmuniy yetarliligini tekshirish.
3. 24.5/24.6/24.7/24.8/24.9 yozuvlari uchun original ID, source locator, versiya, til, approval, author_attestation, independent_review va privacy_scope ni faqat ishonchli manbadan tiklash.
4. ZIP-1 va ZIP-2 original arxivlari topilgach, barcha candidate recordlarni original manbalar bilan item-by-item crosswalk qilish.
5. Near-duplicate va contradiction reyestrini inson ko‘rigidan o‘tkazish.
6. Mazmun/provenance yo‘qolmaganini isbotlaydigan merge ledger tayyorlash.

**Yakuniy qaror:** bu audit candidate datasetlaridagi package-level exact-copy aloqalarini, 883 unique IDni, 24.8 parent mapping anomaliyasini va test/schema bo‘shliqlarini aniqladi. Bu ZIP-1/ZIP-2 to‘liq audit qilinganini yoki integratsiyaga ruxsat berilganini anglatmaydi. Integratsiya va ishlaydigan kodga o‘tish taqiqlangan holatda qoladi.


## 11. 24.8 validation va shard-index hujjatlari bilan qo‘shimcha tekshiruv

24.8 ZIP ichidagi uchta qo‘shimcha artefakt qayta o‘qildi:

- `validation/VALIDATION_24_8_DEEPENING.json`
- `knowledge/real_source_registry_24_8.json`
- `knowledge/shard_index_architecture_24_8.json`

Natijalar:

1. 24.8 validation fayli 10/10 tekshiruv `pass=true` deb qayd etadi. Unda `new_id_unique`, `no_collision_with_635`, `all_have_sources`, `all_have_tree`, `8_domains_present` va boshqa tekshiruvlar bor, ammo alohida `parent_integrity` tekshiruvi yo‘q.
2. 24.8 shard index 65 IDni sakkizta tegishli domain shardiga to‘g‘ri ajratadi: chemistry 9, qolgan yetti domain 8 tadan. Bu domain tasnifini qo‘llab-quvvatlaydi, lekin recordlardagi umumiy parent IDni izohlamaydi.
3. 24.8 source registry ham sakkiz domain uchun alohida source URL ro‘yxatlarini beradi. Shunga qaramay, record-level parent IDlar 65/65 holatda physics/motion yozuviga qaytadi.
4. 24.9 validation faylida esa `parent_integrity=true` deb ko‘rsatilgan. Mustaqil qayta hisobda 14 root va 98 child relation 98/98 holatda to‘g‘ri shu-domain rootga bog‘langan.

Shu sababli 24.8 parent anomaly faqat tashqi ko‘rinishdagi taxmin emas: candidate package ichidagi shard/source registries domain mappingni ko‘rsatsa-da, record-level parent pointer u bilan mos kelmaydi va validation checklist bu aloqani alohida tekshirmagan. Bu hali ham **human-review required** holati; parent IDlarni avtomatik almashtirish mumkin emas.

Validation JSON fayllaridagi pass natijalari package muallifi tomonidan qayd etilgan natijalar sifatida qabul qilindi. Ushbu auditda 24.8 yoki 24.9 regression/benchmark testlari qayta ishga tushirilmadi.
