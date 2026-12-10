# OmniType Comprehensive Feature Implementation Plan

Implement the remaining key feature pillars from the master OmniType specification in a clean, uncluttered, modular architecture.

## User Review Required

> [!NOTE]
> All new features will be integrated cleanly into the Kboard IME architecture and settings app, maintaining clean separation of concerns and high performance.

## Proposed Changes

### [Omni Select & Contextual Actions]
- Create `OmniSelectManager.kt` and `OmniSelectPanel.kt` to provide context-sensitive actions (Define, Proofread, Summarize, Translate, Rewrite, Make Bullets) when text is selected or highlighted.

### [Omni Translate Engine]
- Create `OmniTranslateManager.kt` and `OmniTranslateView.kt` supporting dual-buffer translation (source draft and target preview/composer) and language switching.

### [Omni Clipboard & Vault]
- Create `OmniVaultManager.kt` and `OmniVaultScreen.kt` for scalable, searchable clip management with tags, pinning, search, and expiration rules.

### [DOCX & Document Export]
- Create `DocxExporter.kt` to generate valid Office Open XML Word documents (`.docx`) from clips, notes, or AI summaries.

## Verification Plan

### Automated Tests
- Run Gradle unit tests and check build success (`app:assembleDebug`).

### Manual Verification
- Test Omni Select, Translate, Vault, and DOCX Export flows on the connected device.
