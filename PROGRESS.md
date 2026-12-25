# Typing Master — Progress

## Workflow
1. Android foundation and premium UI
2. Bengali and English typing engine
3. WPM, accuracy, errors, timer, and results
4. Daily goals and progress history
5. Accessibility, performance, and offline checks
6. CI debug build and optional signed release build
7. Complete source ZIP

## Current implementation
- [x] Native Android / Jetpack Compose foundation
- [x] Bengali and English practice content
- [x] Live typing input and performance metrics
- [x] 30 / 60 / 120 second test duration choices
- [x] Local persistent total-session count and best WPM
- [x] Daily session counter and three-session progress indicator
- [x] Daily streak tracking and last-7-days practice chart
- [x] Recent session history (latest five sessions)
- [x] Beginner, Intermediate, and Advanced practice passages
- [x] Dark / Light theme
- [x] GitHub Actions debug APK build
- [x] Workflow configured to create a source ZIP
- [x] Optional signed release build configuration
- [ ] Configure private signing secrets and enable signed release job
- [ ] Full device testing on physical Android phone
- [ ] Final signed release APK validation

## Verified build history
- Builds #8, #9, #10, #11, and #12 succeeded.
- Latest verified feature build #12: https://github.com/alamin999bd/Typing-Master/actions/runs/51252750540
- Workflow now creates debug APK and source ZIP on each push.
- Signed release job is prepared but intentionally disabled until repository signing secrets and ENABLE_SIGNED_RELEASE variable are configured.

## Required signing configuration
Repository Actions secrets:
- TYPING_KEYSTORE_BASE64
- TYPING_KEYSTORE_PASSWORD
- TYPING_KEY_ALIAS
- TYPING_KEY_PASSWORD

Repository Actions variable:
- ENABLE_SIGNED_RELEASE=true

## Build policy
A failed build must be fixed before proceeding. Do not claim the app is device-tested until it has been installed and tested on a physical phone. Never expose signing secrets in source code or logs.

## 1.3.0 — Random practice update
- Added launcher icon and Refresh control for Bangla and English passages at three difficulty levels (8 passages per combination). Refresh excludes the current passage and resets the session.
- Release signing uses existing workflow and secrets. Build verification and device testing pending.

## 2.0.0 — bilingual generator
- Offline word banks by language and difficulty; randomized two-sentence template generator.
- Refresh generates a new passage, excluding the previous passage.
- Custom text mode saves up to 2,000 characters locally.
- Words with typing errors are counted locally and preferentially sampled when available.
- Existing app ID and signing workflow retained.
- Current banks are a starter set, not 10,000 words per language. Templates are not a full natural-language generator.
- Existing metrics use UTF-16 character positions; Bengali grapheme-aware scoring still needs implementation and validation.
- GitHub Actions run 51705555736 succeeded for commit 36ebb73fd51d45c48610dc5b74a555c6785d12b8; debug, release and source artifacts produced.
- Bengali scoring now uses NFC normalization and approximate grouping of marks/virama; full grapheme correctness and physical device testing remain unverified.
- Remaining: expand licensed word banks toward 10,000 per language; validate adaptive practice and custom text on device; verify final release installation and scoring.
- Artifacts: https://github.com/alamin999bd/Typing-Master/actions/runs/51705555736 (download before expiry).

## Launcher icon refresh
- Replaced the pink launcher vector with a navy and teal keyboard mark.
- Existing app ID and signing setup unchanged.
- Build verification for this change is required; physical device validation remains pending.

## Subsequent work
- Refreshed launcher icon (navy/teal); build #37 release, debug and source succeeded.
- Added JVM scoring regression tests; build #40 succeeded with testDebugUnitTest, release and source.
- Expanded original bilingual word lists and allow valid weak words from outside the current level bank in generated practice.
- Added 10,000 distinct filtered FrequencyWords entries per language in offline assets; CC BY-SA 4.0 attribution in app and WORD_DATA_LICENSE.txt. Lists are frequency-based, not individually curated for educational suitability.
- Level-based sampling uses frequency bands, with weak-word injection and previous-passage exclusion.
- Build #49 (commit 36669866c1ca91589fe2339c4deb1d9f9ed9fb56) succeeded: debug with unit tests, signed release, source ZIP.
- Artifacts: https://github.com/alamin999bd/Typing-Master/actions/runs/51711349536
- Physical phone tests remain pending. Bengali grapheme scoring is approximate.

## Practice UI and reading update
- Active target word highlighted based on typed word position; completed words colored by NFC comparison.
- WPM, accuracy and time left moved next to typing input.
- Mixed, Words, Stories, History, World and Science topics; original short bilingual passages.
- Word drills use language-specific banks without random sentence templates.
- Dark mode text contrast improved in practice tip.
- Build verification and physical phone testing pending. Current word tracking uses whitespace boundaries; Bengali IME behavior and keyboard visibility require device tests.
