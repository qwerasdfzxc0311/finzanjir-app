# FINZANJIR — 2026-12-19 Android KB test-catalog scope and source-layer audit

**Repository:** qwerasdfzxc0311/finzanjir-app  
**Audit branch:** finzanjir-knowledge-audit-2026-11  
**Android baseline:** finzanjir-android-v1  
**Scope:** static raw JSON inspection for test/requirement/decision identifiers and their record context. This is not ZIP-1/ZIP-2 original archive verification, test execution, or runtime leakage testing.

## 1. Pre-check: existing audit and branch separation

- Re-read `docs/knowledge_audit/ANDROID_RAW_RECORD_FIELD_COUNTS_AND_SOURCE_SCOPE_RECHECK_2026-12-18_UZ.md`, `ZIP1_SOURCE_MANIFEST_SHA256_UZ.md`, `ZIP1_ANDROID_FULL_CROSSWALK_UZ.md`, `SOURCE_CROSSWALK_DRAFT_UZ.md`, and `README_UZ.md`.
- GitHub compare: audit branch is 66 commits ahead of `finzanjir-android-v1`, 0 behind; all 40 compared files are under `docs/knowledge_audit/`.
- Android baseline HEAD: `f38e0b7253c915e50f84ffe1053a9e40aec12733`.
- Audit branch HEAD before this report: `03da51e905c56fb028792dfc81771f6311ff238a` (previous session's report commit).
- Original ZIP-1/ZIP-2 byte-level verification remains unavailable. Library inventory includes numerous FINZANJIR candidate/rebuild archives, but no confirmed original ZIP-1 or ZIP-2 identity; candidates were not substituted.

## 2. Raw Android knowledge asset inspected

- Branch: `finzanjir-android-v1`
- Path: `app/src/main/assets/finzanjir_knowledge.json`
- Blob SHA: `fc57872f98b33ecec0d182e58354f63ee9d4b7c1`
- JSON parsed: 1,121 records; 1,121 unique IDs.
- All inspected records are `candidate_not_authoritative`; none was promoted or edited.

## 3. Identifier scan: catalog/reference content present in KB candidate records

A literal regex scan across each record's ID + text found the following record-level counts (a record can contain multiple identifiers; counts are not unique-ID counts):

| Token family | Records containing token |
|---|---:|
| REQ-### | 14 |
| TEST-### | 12 |
| DEC-### / DEC-## | 5 |
| SIG-## / SIG-### | 2 |

Examples and original candidate locators:

- `BOOK25-P328-S03`, source section `24-bob, PDF page 328, segment 3`: contains the ID-chain table defining REQ-ID and TEST-ID, plus test protocol context.
- `BOOK25-P329-S01`, `24-bob, PDF page 329, segment 1`: contains requirement/test pair descriptions such as REQ-002 / TEST-002 and REQ-003 / TEST-003.
- `BOOK25-P330-S01`, `24-bob, PDF page 330, segment 1`: contains REQ-023 / TEST-023 and REQ-024 / TEST-024, release-gate and test references.
- `BOOK25-P330-S05`, `24-bob, PDF page 330, segment 5`: contains DEC-01…DEC-05 open-decision register entries.

These are book-page candidate segments describing a proposed requirement/test/decision catalogue. The scan **does not show that regression test questions, test answers, test outcomes, or a test dataset have been imported**. It also does not prove that the whole REQ/TEST/DEC register has been item-by-item crosswalked to ZIP-1 or the Android implementation.

## 4. Governance finding and safe interpretation

- Candidate KB currently includes prose that references test IDs and describes test scenarios/acceptance expectations, because those references appear inside the source book page segments.
- That is not automatically equivalent to inserting a regression-question dataset into active knowledge. However, requirement/test protocol material is not yet clearly separated into a dedicated requirement/test-catalog layer in the current 1,121-record manifest.
- Future source-preserving staging should distinguish at minimum:
  1. explanatory domain knowledge;
  2. requirements and design constraints;
  3. test catalog / test-only prompts and expected outcomes;
  4. unresolved decisions;
  5. archive/history;
  6. author-only/private content.
- Do not delete or rewrite the current records automatically. Preserve full original segment text, source page/segment locator, source version, language, approval, and all original IDs. Any future split should keep parent-to-child lineage and the source text unchanged.
- Test questions must remain excluded from active KB. If a source page contains a test description or test ID, preserve its context and classify it only after human review; do not silently strip it from the original page text.

## 5. Crosswalk limitations

- ZIP-1 inventory has 20 source objects (14 documents + 6 PNG); the candidate extraction does not contain independent visual source records for the 17 PPTX slides or six PNGs.
- ZIP-1's 1,216 source units were previously compared lexically to the 4,671-record V317 active index, not item-by-item to Android's 1,121 records.
- ZIP-2's reported 7,053 source archive records / 4,671 active index and 188 FINZANJIR-domain records remain aggregate prior-audit counts; original ZIP-2 bytes and individual records were not re-opened in this session.
- Original text/context preservation, SHA-256 recomputation, visual/table crosswalk, duplicate lineage, conflict register, approval/author attestation/independent review/privacy/access matrix, and final merge ledger remain incomplete.

## 6. Safety / non-change declaration

- No Android, Kotlin, JSON asset, manifest, V3, V4, or main branch was changed.
- No knowledge record was imported, deleted, shortened, deduplicated, merged, or promoted.
- No regression/test questions were added.
- No BM25, Qwen, or external large model was added to the APK.
- No automatic bank card/transaction blocking was proposed; bank decision authority and partner/cooperation boundaries remain.
- SINBAD/ATMOS remain outside the active FINZANJIR KB.
- No build, device runtime, bank sandbox, or privacy runtime test was performed.

**Decision: integration gate remains closed.** This is a static identifier-and-context scan, not proof of full source transfer or test implementation.
