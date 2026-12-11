# Project MVP Decomposition: Education App Store

This document outlines the roadmap for building the MVP of an education application store, decomposed into Epics with estimated durations and daily tasks.

## Epic 1: Project Foundation & Core Architecture
**Estimated Time:** 1 week
*   **Task 1.1:** Initialize project structure, Gradle configuration, and Jetpack Compose environment (0.5 days)
*   **Task 1.2:** Define Core Domain Models (App, Category) and Mappers (DTO to Domain) (0.5 days)
*   **Task 1.3:** Implement Navigation system and Material3 Theme (1 day)
*   **Task 1.4:** Setup Dependency Injection (Hilt) for Network and Data layers (1 day)
*   **Task 1.5:** Implement Repository pattern and Local Data Source for the catalog (1 day)

## Epic 2: App Catalog & Listing
**Estimated Time:** 2 weeks
*   **Task 2.1:** Implement `AppListRepository` and `GetAppsUseCase` (1 day)
*   **Task 2.2:** Create `AppListViewModel` with `UiState` management (1 day)
*   **Task 2.3:** Build `AppListScreen` UI using `LazyVerticalGrid` (1 day)
*   **Task 2.4:** Implement Category Filtering logic (1 day)
*   **Task 2.5:** Implement Sorting logic (Alphabetical, Rating) (1 day)
*   **Task 2.6:** Implement Search functionality for the catalog (1 day)
*   **Task 2.7:** Write Unit Tests for Repository and UseCase layers (1 day)

## Epic 3: App Details & Showcase
**Estimated Time:** 1 week
*   **Task 3.1:** Implement `AppDetailsRepository` and `GetAppDetailsUseCase` (1 day)
*   **Task 3.2:** Create `AppDetailsViewModel` (1 day)
*   **Task 3.3:** Build `AppDetailsScreen` UI (Header, description, and rating section) (1 day)
*   **Task 3.4:** Integrate image loading library for app icons (0.5 days)
*   **Task 3.5:** Unit Test Data Mappers and Details UseCase (0.5 days)

## Epic 4: App Management (Install & Remove)
**Estimated Time:** 2 weeks
*   **Task 4.1:** Define `InstallAppUseCase` and `RemoveAppUseCase` (1 day)
*   **Task 4.2:** Implement `AppInstallManager` to handle download/installation states (1.5 days)
*   **Task 4.3:** Integrate Install/Remove actions into `AppListScreen` (1 day)
*   **Task 4.4:** Integrate Install/Remove actions into `AppDetailsScreen` (1 day)
*   **Task 4.5:** Implement UI progress indicators for downloading apps (1 day)
*   **Task 4.6:** Unit Test Installation and Removal logic (1 day)
