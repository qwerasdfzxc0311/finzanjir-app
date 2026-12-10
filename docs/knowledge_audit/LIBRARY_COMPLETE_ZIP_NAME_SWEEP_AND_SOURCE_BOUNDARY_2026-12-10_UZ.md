# FINZANJIR — Library ZIP nomlari bo‘yicha to‘liq qayta inventarizatsiya (2026-12-10)

## Tekshiruv doirasi
Library inventarizatsiyasi uch sahifa bo‘yicha barcha pagination cursorlari tugaguncha bajarildi. Maqsad — ZIP-1 va ZIP-2 deb ilgari ta’riflangan asl bilim manbalarini faqat nom yoki o‘xshashlik asosida boshqa paket bilan adashtirmaslik.

## Library inventarizatsiyasi
- Surface: Library
- Sahifalar: 3
- Jami element: 276
- ZIP arxivlari: 95
- Nom mezonlari: ZIP-1/ZIP-2, konsepsiya + qo‘shimcha hujjatlar, V317, Semantic Gate, Domain Expansion va source archive.
- Ushbu mezonlar bo‘yicha aniq ZIP-1 yoki ZIP-2 nomzodi topilmadi.

Nomiga qarab tegishli ko‘rinadigan, ammo asl ZIP-1/ZIP-2 deb tasdiqlanmagan paketlar:
- FINZANJIR_24_7_DOMAIN_SOURCE_PERF_CANDIDATE_v2.zip (va (1)/(2) nusxalari)
- FINZANJIR_7042_RESTORED_DEEPENED_80_SOURCE_RECOVERY_CANDIDATE.zip
- FINZANJIR_REBUILD_9_SOURCE_DOMAIN_REVIEW_CANDIDATE.zip
- FINZANJIR_UNIFIED_CANDIDATE_MASTER_2026-10-06_FINZANJIR_SEMANTIC_ENHANCED.zip
- FINZANJIR_V190_SOURCE_INTEGRATED.zip
- FINZANJIR_V193_100K_SEMANTIC_ROUTER_REPAIR.zip
- FINZANJIR_V194_CANONICAL_MULTI_SOURCE_ROUTER.zip

Bu nomlar faqat Library inventaridan olingan. Paketlarning ichki mazmuni, checksum yoki source manifest bugun tekshirilgani yo‘q. Ular ZIP-1/ZIP-2 o‘rnini bosmaydi.

## Alohida topilgan, lekin ZIP manbasi bo‘lmagan materiallar
Semantic Library qidiruvida FINZANJIR_V187_AUDIT.txt, FINZANJIR_V188_FINAL_AUDIT.txt va V201/V203/V204/V206 HTML artefaktlari chiqdi. Ular ZIP-1 yoki ZIP-2 original arxivi emas. Qidiruv parchalarida tarixiy versiyalar, persistent storage va real bank/PSP integratsiyasi bo‘yicha alohida isbot talab qiladigan cheklovlar qayd etilgan. Bu seansda ular mustaqil runtime sinovidan o‘tkazilmadi; faqat qidiruv natijasi sifatida ko‘rildi.

## GitHub branch va diff nazorati
Repository: qwerasdfzxc0311/finzanjir-app
- Audit branch: finzanjir-knowledge-audit-2026-11
- Audit branch HEAD (tekshiruv boshida): 2e82b701089bb259122eea3eadfb2b1805c650aa
- Android branch: finzanjir-android-v1
- Android HEAD: f38e0b7253c915e50f84ffe1053a9e40aec12733
- Compare: audit branch ahead_by=57, behind_by=0.
- Compare fayllari: 31; barcha ko‘rsatilgan farqlar docs/knowledge_audit/ ichida.
- Android branchga yozuv kiritilmadi.

Compare faqat branchlararo Git farqini ko‘rsatadi; build, APK runtime, bank integratsiyasi yoki bilimlarning to‘liq import qilinganini isbotlamaydi.

## Qaror va cheklovlar
1. ZIP-1/ZIP-2 topildi deb e’lon qilinmaydi.
2. O‘xshash nomli ZIPlar almashtiruvchi manba deb belgilanmaydi.
3. Hech qanday bilim yozuvi birlashtirilmadi, o‘chirilmadi yoki integratsiya qilinmadi.
4. Android/Kotlin/JSON/manifest/APK, V3, V4 va main branchlar o‘zgartirilmadi.
5. BM25/Qwen yoki tashqi katta model qo‘shilmadi.
6. Test savollari bilim qatlamiga ko‘chirilmaydi; general encyclopedia, author-only/private, historical/archive va FINZANJIR domain qatlamlari alohida qolishi shart.
7. Bank karta/tranzaksiyasini avtomatik bloklash taklif qilinmaydi; qaror bank vakolatida qoladi.
8. SINBAD/ATMOS faol FINZANJIR KBga qo‘shilmaydi.

## Keyingi ochiq vazifa
ZIP-1 va ZIP-2 original arxiv baytlarini yoki aniq Library file IDlarini olish. Shundan keyingina arxiv checksum, ichki manifest, har bir hujjat/sahifa/paragraf/jadval/slayd va source-to-record crosswalkni isbot bilan davom ettirish mumkin. Nom inventarizatsiyasi mazmuniy crosswalk emas.

**Integratsiya darvozasi: YOPIQ.** Merge ledger va barcha item-by-item crosswalk dalillari tayyor bo‘lmaguncha ishlaydigan kod yoki bilim bazasiga tegilmaydi.
