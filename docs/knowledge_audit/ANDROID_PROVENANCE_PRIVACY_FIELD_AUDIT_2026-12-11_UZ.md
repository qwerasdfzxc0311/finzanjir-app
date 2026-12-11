# Android baseline: provenance va privacy-scope field audit — 2026-12-11

## Scope and evidence

Repository: `qwerasdfzxc0311/finzanjir-app`

Read-only baseline:
- Branch: `finzanjir-android-v1`
- Commit: `f38e0b7253c915e50f84ffe1053a9e40aec12733`
- Tree: `d70fe88a83fc07b61b59fd7d612af9751859ee45`

Files fetched directly from that commit:
- `app/src/main/java/uz/finzanjir/mobile/FinzanjirKnowledgeBase.kt`
- `app/src/main/assets/knowledge_manifest.json`
- `README-ANDROID-UZ.md`

This is a static source/manifest review. No APK runtime, build, device, bank, or external-provider test was run.

## Findings

### 1. Android Record model: fields actually represented

The Kotlin private `Record` model contains:
- `id`, `text`, `approval`
- `sourceId`, `sourceVersion`, `sourceSection`, `sourcePath`
- `recordType`

The loader reads the corresponding JSON keys, using fallback values for several provenance fields. Search results expose source ID, source version, section, path, and approval.

The model/loader does not represent explicit fields for:
- source locator granularity beyond the single `source_section` and `source_path` strings (e.g. paragraph/table-row/slide locator as a typed structure);
- source language;
- `author_attestation`;
- `independent_review`;
- `privacy_scope` or access classification;
- canonical duplicate lineage / original-ID mapping.

Absence from this Kotlin model is not proof that no such metadata exists elsewhere in every source file. It does mean this Android retrieval model cannot enforce or expose those distinctions through this Record structure as currently written.

### 2. Manifest claims and limitations

The manifest declares 1,121 records, all `candidate_not_authoritative`, with the following breakdown:
- legacy candidate: 33
- layer catalogue candidate: 16
- project concept candidate: 22
- AI architecture candidate: 42
- book chapter summary candidate: 24
- book page candidate: 820
- V14 page candidate: 164

The manifest explicitly records important gaps:
- 33 legacy records may lack original section/page/version provenance;
- V14 diagrams, images, and complex tables may not be fully represented by text extraction;
- the original V14 PDF was not independently imported with a paragraph-level crosswalk;
- the V317 audit's 4,671 records were not fully transferred;
- no authoritative/approved records exist in this prototype snapshot;
- duplicate/conflict UI and approved promotion workflow are not implemented.

These are manifest declarations, not independent proof of source completeness.

### 3. Privacy boundary requiring resolution before any integration

The manifest's `privacy_scope.public_kb` states that all prototype sections and knowledge-search results are visible to visitors and that there is no author-only panel. The Android README repeats that all sections/search results are public.

This conflicts with the required audit separation between:
- public FINZANJIR-domain candidate material;
- author-only/private material;
- historical/archive material;
- general encyclopedia material.

Accordingly, current Android baseline does not demonstrate enforceable separation of author-only/private and historical/archive content. This is a release-readiness blocker for any source set containing such material. Do not import those records into this public prototype until a separately approved access design exists.

### 4. Search and decision boundaries

The reviewed Kotlin code performs token-overlap ranking with phrase/ID bonuses. It does not implement a typed privacy/access filter in the Record model. It returns candidate-status notices and says retrieval match is not proof of truth or expert approval.

The reviewed code does not itself implement automatic card/account/transaction blocking. Bank decision authority must remain outside this knowledge retrieval layer.

No BM25, Qwen, or external large model was added or proposed by this audit.

## Required audit actions (no code changes authorized)

1. For every source item, preserve original text and exact page/paragraph/table-row/slide/image locator, source version, language, approval, author attestation, independent review, and privacy scope.
2. Produce an item-level mapping to Android record IDs; mark missing, partial, ambiguous, and not-applicable explicitly.
3. Keep author-only/private and historical/archive items outside public retrieval; do not infer public approval from source attribution.
4. Record exact duplicates only with complete original-ID/provenance lineage. Keep near-duplicates and contradictions unresolved for human review.
5. Reconcile the 1,121 Android records against the original ZIP-1 and ZIP-2 bytes and checksums. The ZIPs were not present in this source review, so no claim of full ZIP extraction or crosswalk is made.
6. Prepare and independently review a merge ledger before presenting any integration plan. User approval remains required before code changes.

## Outcome

- No Android source, asset, manifest, build configuration, or APK was changed.
- No audit claim is made that ZIP-1 or ZIP-2 is complete or fully represented.
- No knowledge integration is authorized.
- Next priority: source-item crosswalk plus privacy classification, once the original ZIP-1/ZIP-2 archives are available.
