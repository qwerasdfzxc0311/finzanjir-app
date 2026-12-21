# FINZANJIR — 2026-12-21 candidate archive byte-integrity and test-scope audit

**Repository:** qwerasdfzxc0311/finzanjir-app  
**Audit branch:** finzanjir-knowledge-audit-2026-11  
**Android baseline:** finzanjir-android-v1  
**Scope:** verify the exact Library bytes and internal structure of the already-identified `FINZANJIR_24_COMPLETE_CANDIDATE.zip`, check its recorded hashes and duplicate payloads, and rerun only its included offline retrieval/invariant script in a temporary extraction. This is an archive-boundary audit, not ZIP-1/ZIP-2 source identity or crosswalk completion.

## 1. Remote pre-check

- GitHub confirms both named branches exist.
- Android branch HEAD: `f38e0b7253c915e50f84ffe1053a9e40aec12733`.
- Audit branch before this report: `2ae347a879eebf24e6486160c923fe488e683369`.
- Compare before write: audit branch `ahead_by=68`, `behind_by=0`; merge base is the Android baseline.
- All 42 compared files are under `docs/knowledge_audit/`; no app/code/asset file appears in the branch comparison.
- The prior 2026-12-20 archive-boundary report was fetched and reread; this dated report path was not present in the prior comparison.
- ZIP inventory of the Library returned 95 ZIP files, with no filename explicitly identifying the requested original ZIP-1 or ZIP-2. The 24 COMPLETE candidate is present by exact Library file ID `file_000000003ae88210852b2141f1aafcc5`.

## 2. Exact archive byte and ZIP integrity

Materialized the exact Library item as a raw file to the audit workspace (not altered or re-uploaded):

- Name: `FINZANJIR_24_COMPLETE_CANDIDATE.zip`
- Library file ID: `file_000000003ae88210852b2141f1aafcc5`
- Size: `57,201,141` bytes
- Fresh SHA-256: `1ff259c2fdd5bec6cadfb69064b7b18374c335df8318b762be6f1754de72d99a`
- ZIP directory entries: 155 total (133 file entries, 22 directory entries)
- `ZipFile.testzip()`: no corrupt member reported

Fresh SHA-256 exactly matches the value recorded in the previous archive audit. This proves the currently accessible Library bytes match that recorded candidate checksum; it does not establish that the candidate is the original ZIP-1 or ZIP-2.

## 3. Embedded source hash confirmation

Within the candidate, the nested file `source/Finzanjir vlar joylangan.zip` is 16,052,379 bytes and freshly hashes to:

`2294f3b54f85258b75efb95059b6d8d100717aec9167906ceefcb507ff83b390`

This matches the SHA declared in `knowledge/metadata.json` and `docs/MIGRATION_LEDGER.json`. It is a hash match for the named embedded source ZIP only; no item-by-item comparison against ZIP-1/ZIP-2 originals was performed.

Also verified:
- two embedded APK pathnames contain identical bytes (9,105,396 bytes; SHA-256 `3873520e7cd536f1b282555a7dd564bae793caaa8c970aba1c50caa4b19db1aa`);
- two embedded expert DOCX pathnames contain identical bytes (1,955,077 bytes; SHA-256 `f1c579b3194a6a2833593081be55874de9dbe622ec1b8a19d752a782d26a4bf4`);
- the HTML source directory also has three exact duplicate-content pairs (V50 stress-test HTML, V27 knowledge-master HTML, V24 reasoning HTML).

These five duplicate groups were recorded as preserved path/provenance pairs, not deleted or canonicalized. A future exact-dedup operation must retain all original names, IDs, hashes and provenance links.

## 4. Knowledge / test / release boundary

Candidate-internal declarations include:
- `knowledge/metadata.json`: 2,515 records, 44 parsed KB files, 63 source HTML files; 11,924 chunks and 44,000 questions are metadata counts, not independently mapped source items.
- `docs/MIGRATION_LEDGER.json`: 203 canonical candidates, 312 source-knowledge records, 2,000 regression records, 1 future record.
- Test files remain under a separate `tests/` path, including `regression_cases.json`, `stage_11_24_test_matrix.json`, `large_reasoning_suite.jsonl`, and `run_offline_regression.py`.
- `source/SOURCE_PRESERVATION.md` says original source snapshots are retained by hash and not copied into runtime; however, the source APK, source ZIP and DOCX are physically included in this candidate archive under `source/`. This distinction should be stated precisely: included in the package archive, but declared excluded from the runtime tree.
- `VALIDATION_24_FINAL.json` declares a 100,000-case suite, 140 stage tests and other checks PASS. These declarations were not independently rerun here.

## 5. Limited independent rerun

Extracted only the five files required by the candidate's own offline script into a temporary directory; no repository or Library source was edited.

Executed `tests/run_offline_regression.py`:
- exit code: 0
- cases: 1,010 total
- pass: 1,010
- fail: 0
- eight script-level invariant probes: all returned true

This is a fresh pass of the included offline token-overlap retrieval/invariant script in this environment. It does **not** prove factual answer quality, full 100,000-suite execution, bank integration, Android runtime behavior, expert approval, or ZIP-1/ZIP-2 completeness. The test questions/cases remain in the test package and were not added to active knowledge.

## 6. Remaining gaps

1. Original ZIP-1 and ZIP-2 exact Library/file identities, byte sizes and freshly computed SHA-256 remain unconfirmed.
2. ZIP-1 document/page/paragraph/table/slide/image locators (including the stated 17-slide and 6-PNG context) still require item-level crosswalk.
3. ZIP-2 source item → active index → Android 1,121 record mapping still requires item-by-item evidence.
4. Original IDs, version, language, approval, author attestation, independent review, privacy/access scope need per-record audit.
5. Exact duplicate lineage, near-duplicate and conflict registers need source-level review.
6. A merge ledger proving no original content/context was shortened or lost is not complete.

## 7. No-change declaration

- No Android/Kotlin/JSON asset/manifest/APK write.
- No V3, V4, main or Android branch write.
- No knowledge item imported, deleted, shortened, merged, deduplicated, or promoted.
- Test questions remain excluded from active knowledge.
- No BM25/Qwen/external large model added to APK.
- No automatic card/transaction blocking proposed; bank authority and partner boundaries retained.
- SINBAD/ATMOS remain outside active FINZANJIR KB.
- No Android build/runtime or bank sandbox test performed.

**Decision: integration gate remains closed.** This report records a fresh integrity and limited test-script check of a separate candidate archive only; it is not a ZIP-1/ZIP-2 identity confirmation, complete source crosswalk, or merge approval.
