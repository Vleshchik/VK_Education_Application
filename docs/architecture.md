# Project Architecture

This document describes the architecture of the VK Education application. The project follows a Clean Architecture approach with a clear separation of concerns between layers.

## Layers Overview

### Presentation Layer (`presentation/`)
- **Responsibility:** UI, ViewModels, State management, and Navigation.
- **Flow:**
    - **ViewModels:** Hold the UI state and handle user actions. They receive dependencies via constructor injection (Hilt).
    - **Screens:** Composable functions that observe the `uiState` from the ViewModel using `collectAsStateWithLifecycle()`.
    - **Components:** Small, reusable UI pieces (e.g., `AppDetailsHeader`, `ShowcaseBlock`).
- **State Observation:** When the `_uiState` (a `MutableStateFlow`) in the ViewModel is updated, the Composable observing it automatically recomposes to reflect the new state.

### Domain Layer (`domain/`)
- **Responsibility:** Business logic, UseCases, and Domain Models.
- **Components:**
    - **UseCases:** Single-purpose classes that represent a specific business action (e.g., `GetAppDetailsUseCase`).
    - **Models:** Pure Kotlin data classes used across all layers (e.g., `App`, `AppDetailsData`).

### Data Layer (`data/`)
- **Responsibility:** Data fetching, persistence, and mapping.
- **Components:**
    - **Repositories:** Interfaces and implementations that provide data to the Domain layer.
    - **Sources:** Remote (API) and Local (Room/DataStore) data sources.
    - **DTOs:** Data Transfer Objects used for networking, mapped to Domain models by `Mappers`.

### Dependency Injection (`di/`)
- **Responsibility:** Providing instances of classes to the components that need them.
- **Hilt:** Used to inject Repositories into UseCases and UseCases into ViewModels.

## Example: Getting App Details

1. **ViewModel:** `AppDetailsViewModel` is injected with `GetAppDetailsUseCase`.
2. **Action:** `ViewModel` calls `getAppDetails(appId)` inside its `load()` function.
3. **UseCase:** `GetAppDetailsUseCase` calls `AppDetailsRepository.getAppDetails(appId)`.
4. **Repository:** `AppDetailsRepositoryImpl` fetches data from `AppLocalDataSource`.
5. **Data Flow:**
    - `AppLocalDataSource` returns `List<AppDto>`.
    - The Repository uses `AppDtoMapper` to convert `AppDto` to `App` domain models.
    - The UseCase returns `AppDetailsData` to the ViewModel.
    - The ViewModel updates `_uiState` to `AppDetailsUiState.Content`.
    - `AppDetailsScreen` recomposes and displays the content.

## Key File Links
- [AppDetailsViewModel](file:///C:/Users/vlesh/StudioProjects/VK_Education_Application/app/src/main/java/com/example/vk_education_application/feature/appdetails/presentation/AppDetailsViewModel.kt)
- [AppDetailsScreen](file:///C:/Users/vlesh/StudioProjects/VK_Education_Application/app/src/main/java/com/example/vk_education_application/feature/appdetails/presentation/AppDetailsScreen.kt)
- [GetAppDetailsUseCase](file:///C:/Users/vlesh/StudioProjects/VK_Education_Application/app/src/main/java/com/example/vk_education_application/feature/appdetails/domain/GetAppDetailsUseCase.kt)
- [AppDetailsRepositoryImpl](file:///C:/Users/vlesh/StudioProjects/VK_Education_Application/app/src/main/java/com/example/vk_education_application/feature/appdetails/data/AppDetailsRepositoryImpl.kt)
