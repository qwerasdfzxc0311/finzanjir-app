# FINZANJIR — 2026-12-30 raw candidate archive integrity recheck and source identity boundary

**Repository:** qwerasdfzxc0311/finzanjir-app  
**Audit branch:** finzanjir-knowledge-audit-2026-11  
**Android baseline:** finzanjir-android-v1  
**Scope:** reread prior archive-boundary and byte-integrity reports; materialize the two already-listed Library candidate ZIPs; freshly calculate SHA-256, ZIP member counts, uncompressed totals and CRC/member integrity; compare the candidate V-series archive hash with the embedded source hash declared in the 24 COMPLETE candidate. This is archive integrity/identity-boundary work only, not ZIP-1/ZIP-2 confirmation or item crosswalk completion.

## 1. GitHub pre-check

Fresh GitHub connector compare:
- Android baseline HEAD: f38e0b7253c915e50f84ffe1053a9e40aec12733
- Audit branch: 77 commits ahead, 0 behind
- Compare lists 50 paths, all under docs/knowledge_audit/
- No Android app source, active KB asset, manifest, or APK path in the compare
- Existing reports 24_COMPLETE_CANDIDATE_BYTE_INTEGRITY_AND_TEST_SCOPE_2026-12-21_UZ.md and 24_COMPLETE_CANDIDATE_ARCHIVE_BOUNDARY_SECURITY_AUDIT_2026-12-09_UZ.md were fetched and reread.

## 2. Fresh raw Library archive integrity results

### Candidate A — Finzanjir vlar joylangan.zip
- Library ID: libfile_7f44d834fda4819183cc2013ebd746db
- Materialized path: /mnt/data/files/Finzanjir vlar joylangan.zip
- Size: 16,052,379 bytes
- Fresh SHA-256: 2294f3b54f85258b75efb95059b6d8d100717aec9167906ceefcb507ff83b390
- ZIP integrity: ZipFile.testzip() returned no corrupt member
- Members: 66 total
- Total uncompressed bytes: 73,307,489
- Member types by suffix: 63 HTML, 3 JSON; 0 PDF, 0 DOCX, 0 PPTX, 0 PNG, 0 TXT among listed ZIP members

This is a V-series HTML/JSON project archive. Its name and contents do not prove it is the original ZIP-1 or ZIP-2 knowledge source.

### Candidate B — FINZANJIR_24_COMPLETE_CANDIDATE.zip
- Library ID: libfile_94a25d8bdd708191a8ef4da4a52ec8ed
- Materialized path: /mnt/data/files/FINZANJIR_24_COMPLETE_CANDIDATE.zip
- Size: 57,201,141 bytes
- Fresh SHA-256: 1ff259c2fdd5bec6cadfb69064b7b18374c335df8318b762be6f1754de72d99a
- ZIP integrity: ZipFile.testzip() returned no corrupt member
- Members: 155 total
- Total uncompressed bytes: 144,962,401
- Member types by suffix: 64 HTML, 51 JSON, 2 DOCX, 2 TXT; 0 PDF, 0 PPTX, 0 PNG among listed ZIP members

The fresh checksum exactly matches the 2026-12-21 audit record for this same candidate archive. The archive remains a candidate, not ZIP-1 or ZIP-2.

## 3. Nested source archive hash match

Candidate B contains a nested file named Finzanjir vlar joylangan.zip, size 16,052,379 bytes, SHA-256:

2294f3b54f85258b75efb95059b6d8d100717aec9167906ceefcb507ff83b390

This exactly matches the freshly computed SHA-256 of Candidate A and the source hash previously declared in candidate metadata. It proves byte identity between the currently accessible standalone Library archive and the nested archive payload. It does **not** establish that either is the original ZIP-1 or ZIP-2.

## 4. Evidence limits and next open work

Still unproven:
1. Which exact Library item or conversation attachment is the original ZIP-1 and ZIP-2.
2. Original-source SHA-256, original member manifest, and author/source identity.
3. ZIP-1 complete PDF/DOCX/PPTX/PNG page/paragraph/table/slide/shape/image locator crosswalk.
4. ZIP-2 source item → V317 active index → Android record item-by-item crosswalk.
5. Per-record source IDs, version, language, approval, author_attestation, independent_review, privacy/access scope.
6. Exact duplicate lineage, human-reviewed near-duplicate/conflict register, and merge ledger proving no content or context loss.

No ZIP was extracted wholesale into an active knowledge set, and no source text was claimed to be fully migrated.

## 5. No-change declaration

- No Android/V3/V4/main branch write.
- No Kotlin, active KB JSON, manifest, or APK modification.
- No knowledge import, delete, shorten, merge, deduplicate, or promotion.
- Test questions remain excluded from active knowledge.
- No BM25/Qwen/external large model added to APK.
- No automatic bank card/transaction blocking proposed; bank authority and partner boundaries retained.
- SINBAD/ATMOS remain outside active FINZANJIR KB.
- No Android build, runtime test, or bank sandbox test performed.

**Decision: integration gate remains closed.** This run freshly establishes ZIP integrity and byte identity between two Library candidate files, but does not identify original ZIP-1/ZIP-2 or complete their item-by-item crosswalk.
