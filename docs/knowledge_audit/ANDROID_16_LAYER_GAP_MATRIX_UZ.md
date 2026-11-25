# FINZANJIR Android — 16 qatlam bo‘yicha dastlabki implementatsiya farqi

**Taqqoslangan branch:** finzanjir-android-v1  
**Audit branch:** finzanjir-knowledge-audit-2026-11  
**Maqom:** statik kod ko‘rigi; real qurilma, bank sandbox yoki production sinovi emas.

Ushbu matritsa 16 qatlam hujjatidagi talablar bilan Android Kotlin/Compose prototipining ko‘rilgan kodini taqqoslaydi. Ekranda nom yoki matn ko‘rinishi qatlamning to‘liq ishlayotganini anglatmaydi.

| Qatlam | Hujjatdagi vazifa | Ko‘rilgan Android dalili | Dastlabki holat |
|---|---|---|---|
| L01 Evidence & Data Provenance | Manba, vaqt, kelib chiqish va dalil yaxlitligi | KB javobida source ID/version/section/path ko‘rsatiladi; real tranzaksiya dalil oqimi yo‘q | **Qisman** — faqat bilim yozuvi manbasi |
| L02 Data Quality & Reliability | To‘liqlik, eskirish, dublikat, noto‘g‘ri format nazorati | Real bank ma’lumot ingestioni va data-quality pipeline ko‘rilmadi | **Mavjudligi tasdiqlanmagan** |
| L03 Risk & Uncertainty | Risk va noaniqlikni dalil bilan ajratish | Statik demo jarayoni va izohlar bor; kalibrlangan risk modeli yo‘q | **Demo/konsept** |
| L04 Human Oversight & Correction | Vakolatli inson ko‘rigi va tuzatish | Human Review ekrani statik checklist ko‘rsatadi; haqiqiy ish navbati/rol tekshiruvi yo‘q | **UI namoyishi** |
| L05 Rule & Model Governance | Qoida/model versiyasi, tasdiq, rollback | Kodda boshqariladigan rule registry yoki tasdiqlash jarayoni ko‘rilmadi | **Mavjudligi tasdiqlanmagan** |
| L06 Data Disclosure & Sharing Control | Qonuniy, minimal va ruxsatli almashuv | Bank adapteri yoki data-sharing ruxsat mexanizmi yo‘q | **Mavjudligi tasdiqlanmagan** |
| L07 Automation Safety & Control | Xavfsiz avtomatlashtirish, pauza, kill switch | Real avtomatik bank amali yo‘q; xavfsizlik matni faqat tushuntirish darajasida | **Mavjudligi tasdiqlanmagan** |
| L08 Transaction Chain & Case Correlation | Tranzaksiya zanjiri va Case bog‘lash | Case DEMO yozuvi va jarayon tavsifi statik; real bog‘lash engine yo‘q | **Demo/konsept** |
| L09 Citizen Transparency & Appeal | Fuqaro ko‘rinishi, tuzatish va shikoyat | Alohida fuqarolik workflow va appeal backend ko‘rilmadi | **Mavjudligi tasdiqlanmagan** |
| L10 Privacy & Data Lifecycle | Ma’lumotga kirish, saqlash, o‘chirish | Real shaxsiy/bank ma’lumoti ulanmagan; server-side lifecycle yo‘q | **Mavjudligi tasdiqlanmagan** |
| L11 Security Incident Response | Hodisani aniqlash, javob va tiklash | Android prototipida operatsion incident-response backend ko‘rilmadi | **Mavjudligi tasdiqlanmagan** |
| L12 Knowledge Governance & AI Reliability | Bilim maqomi, manba, AI cheklovi, tuzatish | Candidate maqomi va manba izi ko‘rsatiladi; mustaqil tasdiq workflow va to‘liq conflict handling yo‘q | **Qisman** |
| L13 Testing & Independent Evaluation | Regressiya, mustaqil baholash, dalil | GitHub Actions assembleDebug build mavjud; bu 16 qatlam testlari yoki ekspert bahosi emas | **Qisman — faqat build dalili** |
| L14 Bank Integration Readiness | Bank bilan kelishuv, API, sandbox, security acceptance | README bank API va real ma’lumot ulanmaganini bildiradi | **Kelajak talabi** |
| L15 Performance & Capacity Management | Yuklama, latency, sig‘im va degradatsiya | Yuklama/stress benchmark dalili ko‘rilmadi | **Mavjudligi tasdiqlanmagan** |
| L16 Impact & Harm Reduction | FP/FN, zarar, foyda va ta’sirni o‘lchash | Pilot ground truth/KPI o‘lchovi yo‘q | **Mavjudligi tasdiqlanmagan** |

## Namoyishda qanday ko‘rsatish kerak

- Hozirgi APK’da haqiqatan ko‘rsatiladigan narsalar: ekranlar, statik jarayon tavsifi, sintetik signal/Case, bilim qidiruvi va topilgan bilim yozuvlarining manba metama’lumoti.
- Hozircha ishlayotgan deb aytilmaydigan narsalar: real bank signal oqimi, real karta/operatsiya, banklararo Case uzatish, server RBAC, real Human Review navbati, real-time monitoring, avtomatik bloklash, production incident response.
- GitHub Actions assembleDebug muvaffaqiyati faqat build kompilyatsiyasini tasdiqlaydi. U qurilmaga o‘rnatish, barcha ekranlarning runtime xulqi, bank integratsiyasi yoki xavfsizlik qabulini isbotlamaydi.

## Keyingi kod auditida tekshiriladigan narsalar

1. Bilim bazasining JSON schema va har bir yozuv maydonlari.
2. 1,121 yozuvning to‘liq soni, record type, source coverage va duplicate mapping.
3. AI qidiruvining query frame, domain filtering, source ranking, contradiction handling, abstention va javob-savol mosligi.
4. Muallif tasdig‘i va mustaqil ekspert/bank tasdig‘ining UI’da ikki alohida o‘q sifatida ko‘rsatilishi.
5. Sintetik demo ma’lumotlar production ma’lumotidan aniq ajratilishi.
6. Testlar uchun mustaqil holdout to‘plami va qayta bajariladigan natijalar.

**Muhim:** bu matritsa kodning ko‘rilgan qismiga asoslangan statik audit. Kodda topilmagan imkoniyat boshqa faylda bor-yo‘qligi alohida tekshirilmaguncha “umuman mavjud emas” deb qat’iy xulosa qilinmaydi.


---

## 2026-11-25 — 16 qatlam katalogi provenance qayta tekshiruvi

**Tekshiruv turi:** Android JSONdagi 16 ta katalog yozuvi va ularning bevosita V4 katalog manbasi o‘rtasidagi item-level moslik. Bu ZIP-1 asl arxivini qayta ochish yoki batafsil DOCX matnini tasdiqlash emas.

### 1. Tekshirilgan Git obyektlari

| Obyekt | Branch | Git blob SHA | Natija |
|---|---|---|---|
| `app/src/main/assets/finzanjir_knowledge.json` | `finzanjir-android-v1` | `fc57872f98b33ecec0d182e58354f63ee9d4b7c1` | 1,121 JSON yozuvi parse qilindi |
| `finzanjir_v4/LAYER_CATALOG_SOURCE_UZ.md` | `finzanjir-android-v1` | `183bc807a9c8db6e2313bb70603cf62992bd9c00` | 16 qatorli V4 katalogi to‘liq o‘qildi |
| `app/src/main/assets/knowledge_manifest.json` | `finzanjir-android-v1` | `a946e6292d4b1bd65b570b414a70694107f5e2c1` | Manifest metadata qayta tekshirildi |

### 2. 16 yozuvning item-by-item katalog mosligi

Android JSONda `record_type=layer_catalog_candidate` bo‘lgan **16 yozuv** bor. Ularning IDlari `V4-L01`…`V4-L16`; IDlar noyob va L01–L16 oralig‘i to‘liq. V4 katalog Markdown jadvalidagi 16 qatlam IDsi va nomi bilan birma-bir mos keldi.

| Original layer ID | Android record ID | Katalogdagi nom |
|---|---|---|
| L01 | `V4-L01` | Evidence & Data Provenance |
| L02 | `V4-L02` | Data Quality & Reliability |
| L03 | `V4-L03` | Risk & Uncertainty |
| L04 | `V4-L04` | Human Oversight & Correction |
| L05 | `V4-L05` | Rule & Model Governance |
| L06 | `V4-L06` | Data Disclosure & Sharing Control |
| L07 | `V4-L07` | Automation Safety & Control |
| L08 | `V4-L08` | Transaction Chain & Case Correlation |
| L09 | `V4-L09` | Citizen Transparency & Appeal |
| L10 | `V4-L10` | Privacy & Data Lifecycle |
| L11 | `V4-L11` | Security Incident Response |
| L12 | `V4-L12` | Knowledge Governance & AI Reliability |
| L13 | `V4-L13` | Testing & Independent Evaluation |
| L14 | `V4-L14` | Bank Integration Readiness |
| L15 | `V4-L15` | Performance & Capacity Management |
| L16 | `V4-L16` | Impact & Harm Reduction |

### 3. Tasdiq va holat metadata

16/16 yozuvda quyidagi qiymatlar bir xil:

- `record_type=layer_catalog_candidate`;
- `approval=candidate_not_authoritative`;
- `language=uz`;
- `source_id=SRC-V4-LAYER-CATALOG`;
- `source_version=V1 source catalogue; v4 repository snapshot 2026-11-09`;
- `source_path=finzanjir_v4/LAYER_CATALOG_SOURCE_UZ.md`;
- `source_section=Lxx layer catalogue row` (har bir yozuv o‘z Lxx IDsi bilan);
- matn ichidagi joriy katalog holati: `PLANNED`.

16/16 yozuvda `source_page`, `author_attestation` va `independent_review` maydonlari yo‘q. Demak, bu 16 yozuv katalog nomi/vazifasining candidate ko‘rinishini tasdiqlaydi; muallif tasdig‘i, mustaqil ekspert tasdig‘i yoki implementatsiya dalilini bermaydi.

### 4. ZIP-1dagi ikki xil 16 qatlam manbasini ajratish

Oldingi `ZIP1_SOURCE_MANIFEST_SHA256_UZ.md` quyidagi ikki alohida manbani qayd etadi. Ularning SHA-256 qiymatlari eski manifestdan ko‘chirildi; asl ZIP-1 va ichki fayllar bugungi Library inventarida topilmagani sababli bu yugurishda qayta hisoblanmadi.

| ZIP-1 ichidagi manba | Oldingi manifestdagi tuzilma | Oldingi manifestdagi SHA-256 |
|---|---|---|
| `FINZANJIR_16_QATLAM_CHUQUR_TUSHUNTIRISH_V3_TUZATILGAN.docx` | 305 paragraf; 3 jadval; 24 jadval qatori; 38,909 belgi | `bc9363076bd68a6ac06bb55e5363d5822bf99630ac0f0f8ff1d4b082a377d655` |
| `FINZANJIR_16_QATLAM_TALABLAR_VA_SINOVLAR_REYESTRI.pdf` | 4 sahifa; 16,666 belgi | `0fd4780c1f3ab4f0db2fbd1796e37b0d48b73c1f74d64da888328b568376beee` |

V4 katalog faylining o‘zi manba sifatida **“16 qatlam talablar va sinovlar reyestri V1 (L01–L16, REQ-001…REQ-016)”** deb ko‘rsatadi va talab/testlarni `TAKLIF / TASDIQLANMAGAN` deb belgilaydi. Shuning uchun Androiddagi 16 yozuvning bevosita tasdiqlangan lineage’i — V4 katalog Markdown fayli. Ularni 305 paragrafli chuqur tushuntirish DOCX’ining to‘liq nusxasi yoki uning 329 source unit’iga tenglashtirish mumkin emas.

Hozirgi yozuv metadata’sida PDF sahifasi, DOCX paragraf/jadval qatori yoki individual `REQ`/`TEST` IDsi bilan bog‘lovchi locator yo‘q. Shu sababli 16 yozuv ↔ original PDF/DOCX o‘rtasidagi item-level crosswalk hali ochiq.

### 5. Original manba mavjudligi qayta tekshiruvi

2026-11-25 kuni Library inventarining 276 elementi uch sahifa bo‘yicha ko‘rildi; shundan 95 tasi ZIP fayl. Conversation surface’da biriktirilgan fayl yo‘q edi. Quyidagilar aynan nomi bo‘yicha topilmadi:

- ZIP-1: `Finzanjir konsepsiyasi va qoshimcha malumotlar hujjatlar (1).zip`;
- ZIP-2: `FINZANJIR_V317_SEMANTIC_GATE_PLUS_DOMAIN_EXPANSION.zip`;
- yuqorida ko‘rsatilgan 16 qatlam DOCX va talab/sinov PDF’ining alohida Library nusxalari.

Boshqa nomdagi FINZANJIR ZIP arxivlari asl ZIP-1/ZIP-2 o‘rniga qabul qilinmadi.

### 6. Manifest branch metadata nomuvofiqligi

`knowledge_manifest.json` ichidagi `branch` qiymati `finzanjir-v4-unified-workflow-uz`, lekin fayl amalda `finzanjir-android-v1` branchidan o‘qildi. Bu manifestdagi tarixiy/source metadata nomuvofiqligi sifatida qayd etiladi; manifest o‘zgartirilmadi.

### 7. Audit qarori

- 16 ta Android katalog yozuvi V4 katalogining 16 qatori bilan birma-bir mosligi tasdiqlandi.
- Bu **faqat katalog crosswalk’i**; ZIP-1ning original DOCX/PDF matni, sahifa/paragraf/jadval lokatorlari yoki barcha talab/testlar import qilinganini isbotlamaydi.
- 16 qatlamning barchasi `PLANNED` va `candidate_not_authoritative`; hech biri ishlaydigan modul yoki ekspert tasdig‘i sifatida ko‘rsatilmaydi.
- Hech qanday yozuv o‘chirilmagan, qisqartirilmagan yoki birlashtirilmagan.
- Kotlin, JSON asset, manifest, APK va Android/V3/V4/main branchlari o‘zgartirilmadi. Build yoki qurilma sinovi bajarilmadi.
- Bilim integratsiyasiga ruxsat yo‘q; original ZIP manbalari va item-level crosswalk hali talab qilinadi.
