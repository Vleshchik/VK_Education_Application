# AI Agent Instructions

This file contains instructions for the AI agent to ensure consistent and high-quality development within the VK Education project.

## Code Style & Principles
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose
- **Architecture:** Clean Architecture (Presentation, Domain, Data)
- **State Management:** MVVM with `StateFlow` and `collectAsStateWithLifecycle()`.
- **Dependency Injection:** Hilt.
- **Naming:** Follow standard Kotlin naming conventions. Use descriptive names for variables and functions.
- **Consistency:** Maintain the existing patterns found in the codebase (e.g., UseCase return types, UI State definitions).

## Commit Rules
- Use **Conventional Commits** (e.g., `feat: ...`, `fix: ...`, `docs: ...`, `test: ...`, `refactor: ...`).
- Include a brief description of the change.

## Build & Verification Commands
- **Build Debug APK:** `./gradlew assembleDebug`
- **Run Unit Tests:** `./gradlew test`
- **Run Instrumented Tests:** `./gradlew connectedAndroidTest`
- **Clean Project:** `./gradlew clean`

## Workflow
1. **Research:** Read `docs/architecture.md` and explore existing files in the target feature before making changes.
2. **Plan:** Propose a plan to the user before modifying files.
3. **Implement:** Make surgical changes using specialized tools (`replace_file_content`, `multi_replace_file_content`).
4. **Verify:** Verify the changes by checking the logs, running tests, or reviewing the UI.

## Important Links
- [Architecture Overview](docs/architecture.md)
